package com.ecofinds;
import static com.ecofinds.Domain.*;
import jakarta.persistence.*;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.beans.factory.annotation.Value;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.math.BigDecimal;
import java.net.*;
import java.net.http.*;
import java.time.Duration;
import java.util.*;
import java.util.stream.Collectors;

@RestController @RequestMapping("/api") @Transactional
public class Marketplace {
 @PersistenceContext EntityManager em;
 private final TokenService token; private final BCryptPasswordEncoder encoder; private final ObjectMapper json;
 @Value("${eco.ai.url}") String aiUrl;
 Marketplace(TokenService t,BCryptPasswordEncoder e,ObjectMapper j){token=t;encoder=e;json=j;}
 static ResponseStatusException bad(String message){return new ResponseStatusException(HttpStatus.BAD_REQUEST,message);}
 static ResponseStatusException forbidden(){return new ResponseStatusException(HttpStatus.FORBIDDEN,"You do not have permission.");}
 static String str(Map<String,Object> m,String key){return Objects.toString(m.get(key),"").trim();}
 static String field(Map<String,Object> m,String key,int max,boolean required){String s=str(m,key);if(s.length()>max||(required&&s.isBlank()))throw bad("Invalid "+key);return s;}
 static Long id(Map<String,Object> m,String key){try{return Long.parseLong(str(m,key));}catch(Exception e){throw bad("Invalid "+key);}}
 Account user(HttpServletRequest request){Account a=em.find(Account.class,token.require(request));if(a==null)throw forbidden();return a;}
 Product product(Long id){Product p=em.find(Product.class,id);if(p==null)throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Product not found.");return p;}
 Product lock(Long id){Product p=em.find(Product.class,id,LockModeType.PESSIMISTIC_WRITE);if(p==null)throw bad("Product not found.");return p;}
 Map<String,Object> account(Account a){return Map.of("id",a.id,"name",a.name,"email",a.email,"role",a.role);}
 Map<String,Object> auth(Account a){return Map.of("user",account(a),"token",token.issue(a.id));}
 @GetMapping("/health") public Map<String,Object> health(){return Map.of("status","UP","database","connected","version","1.0.0");}
 @PostMapping("/auth/register") public Map<String,Object> register(@RequestBody Map<String,Object> m){
  String email=field(m,"email",200,true).toLowerCase(Locale.ROOT), pass=field(m,"password",72,true);
  if(!email.matches("[^@\\s]+@[^@\\s]+\\.[^@\\s]+")||pass.length()<8)throw bad("Use a valid email and at least 8 password characters.");
  if(!em.createQuery("from Account a where a.email=:email",Account.class).setParameter("email",email).getResultList().isEmpty())throw bad("Email already registered.");
  Account a=new Account();a.email=email;a.name=field(m,"name",80,true);a.passwordHash=encoder.encode(pass);em.persist(a);return auth(a);
 }
 @PostMapping("/auth/login") public Map<String,Object> login(@RequestBody Map<String,Object> m){
  var list=em.createQuery("from Account a where a.email=:email",Account.class).setParameter("email",str(m,"email").toLowerCase(Locale.ROOT)).getResultList();
  if(list.isEmpty()||!encoder.matches(str(m,"password"),list.getFirst().passwordHash))throw new ResponseStatusException(HttpStatus.UNAUTHORIZED,"Invalid email or password.");return auth(list.getFirst());
 }
 @GetMapping("/me") public Map<String,Object> me(HttpServletRequest r){return account(user(r));}
 List<Product> catalog(){return em.createQuery("from Product p where p.active=true and p.quantity>0 order by p.createdAt desc",Product.class).getResultList();}
 int transparency(Product p){return (p.material.isBlank()?0:25)+(p.conditionLabel.isBlank()?0:25)+(p.evidence.isBlank()?0:25)+(p.description.length()>=30?25:0);}
 Map<String,Object> view(Product p){
  Account a=em.find(Account.class,p.sellerId);Map<String,Object> m=new LinkedHashMap<>();
  m.put("id",p.id);m.put("sellerId",p.sellerId);m.put("seller",a==null?"Community seller":a.name);
  m.put("title",p.title);m.put("category",p.category);m.put("condition",p.conditionLabel);m.put("price",p.price);m.put("quantity",p.quantity);m.put("active",p.active);
  m.put("image",p.image);m.put("location",p.location);m.put("description",p.description);m.put("material",p.material);m.put("brand",p.brand);m.put("evidence",p.evidence);m.put("transparency",transparency(p));m.put("createdAt",p.createdAt);return m;
 }
 @GetMapping("/products") public Map<String,Object> products(@RequestParam(defaultValue="") String q,@RequestParam(defaultValue="All") String category,@RequestParam(defaultValue="All") String condition,@RequestParam(defaultValue="newest") String sort,@RequestParam(defaultValue="0") int page,@RequestParam(defaultValue="48") int size){
  String query=q.toLowerCase(Locale.ROOT).trim();
  List<Product> list=catalog().stream().filter(p->(category.equals("All")||p.category.equalsIgnoreCase(category))&&(condition.equals("All")||p.conditionLabel.equalsIgnoreCase(condition))&&(query.isBlank()||(p.title+" "+p.description+" "+p.material+" "+p.category+" "+p.brand).toLowerCase(Locale.ROOT).contains(query))).collect(Collectors.toCollection(ArrayList::new));
  if(sort.equals("price-low"))list.sort(Comparator.comparing(p->p.price));else if(sort.equals("price-high"))list.sort(Comparator.comparing((Product p)->p.price).reversed());else if(sort.equals("transparent"))list.sort(Comparator.comparingInt(this::transparency).reversed());
  int limit=Math.max(1,Math.min(100,size));return Map.of("items",list.stream().skip((long)Math.max(0,page)*limit).limit(limit).map(this::view).toList(),"total",list.size());
 }
 @GetMapping("/products/{id}") public Map<String,Object> detail(@PathVariable Long id){return view(product(id));}
 void event(Product p,String type,String note){Lifecycle l=new Lifecycle();l.productId=p.id;l.type=type;l.note=note;em.persist(l);}
 @GetMapping("/products/{id}/passport") public Map<String,Object> passport(@PathVariable Long id){
  Product p=product(id);return Map.of("product",view(p),"events",em.createQuery("from Lifecycle l where l.productId=:id order by l.createdAt,l.id",Lifecycle.class).setParameter("id",id).getResultList(),"notice","Seller-provided information; not independently certified.");
 }
 @GetMapping("/seller/products") public List<Map<String,Object>> seller(HttpServletRequest r){return em.createQuery("from Product p where p.sellerId=:u order by p.createdAt desc",Product.class).setParameter("u",user(r).id).getResultList().stream().map(this::view).toList();}
 static final Set<String> CATEGORIES=Set.of("Home & living","Fashion","Electronics","Personal care","Outdoors","Books");
 static final Set<String> CONDITIONS=Set.of("Like new","Pre-loved","Refurbished","Upcycled","New");
 void fill(Product p,Map<String,Object> m){
  p.title=field(m,"title",120,true);p.category=field(m,"category",40,true);p.conditionLabel=field(m,"condition",30,true);
  if(!CATEGORIES.contains(p.category)||!CONDITIONS.contains(p.conditionLabel))throw bad("Select a valid category and condition.");
  p.description=field(m,"description",3000,true);p.material=field(m,"material",100,false);p.brand=field(m,"brand",100,false);p.location=field(m,"location",120,true);p.evidence=field(m,"evidence",1000,false);
  String image=field(m,"image",500,false);p.image=(image.startsWith("/images/")||image.startsWith("https://"))?image:"/images/bottle.jpg";
  try{p.price=new BigDecimal(str(m,"price")).setScale(2,java.math.RoundingMode.HALF_UP);p.quantity=Integer.parseInt(str(m,"quantity"));}catch(Exception e){throw bad("Enter a valid price and quantity.");}
  if(p.price.signum()<=0||p.price.compareTo(new BigDecimal("1000000"))>0||p.quantity<0||p.quantity>1000)throw bad("Price or quantity is outside the supported range.");
 }
 @PostMapping("/seller/products") public Map<String,Object> create(HttpServletRequest r,@RequestBody Map<String,Object> m){Product p=new Product();p.sellerId=user(r).id;fill(p,m);em.persist(p);event(p,"LISTED","Listed in Eco Finds");return view(p);}
 @PutMapping("/seller/products/{id}") public Map<String,Object> edit(HttpServletRequest r,@PathVariable Long id,@RequestBody Map<String,Object> m){Product p=lock(id);if(!p.sellerId.equals(user(r).id))throw forbidden();fill(p,m);event(p,"UPDATED","Seller updated listing details");return view(p);}
 @DeleteMapping("/seller/products/{id}") public Map<String,Object> delete(HttpServletRequest r,@PathVariable Long id){Product p=lock(id);if(!p.sellerId.equals(user(r).id))throw forbidden();p.active=false;event(p,"ARCHIVED","Listing archived");return Map.of("ok",true);}
 @PostMapping("/seller/products/{id}/events") public Map<String,Object> lifecycle(HttpServletRequest r,@PathVariable Long id,@RequestBody Map<String,Object> m){Product p=lock(id);if(!p.sellerId.equals(user(r).id))throw forbidden();String type=field(m,"type",30,true);if(!Set.of("REPAIRED","REFURBISHED","INSPECTED","RELISTED").contains(type))throw bad("Unsupported event type");if(type.equals("RELISTED"))p.active=true;event(p,type,field(m,"note",1000,true));return Map.of("ok",true);}
 @GetMapping("/products/{id}/insights") public Map<String,Object> insights(@PathVariable Long id) {
  Product p=product(id);List<Product> other=catalog().stream().filter(x->!x.id.equals(id)&&x.category.equals(p.category)).toList();
  List<BigDecimal> prices=other.stream().map(x->x.price).sorted().toList();
  BigDecimal median=prices.isEmpty()?p.price:prices.size()%2==1?prices.get(prices.size()/2):prices.get(prices.size()/2-1).add(prices.get(prices.size()/2)).divide(BigDecimal.valueOf(2));
  List<Map<String,Object>> candidates=other.stream().map(x->Map.<String,Object>of("id",x.id,"text",x.title+" "+x.material+" "+x.description)).toList();
  List<Product> ranked=new ArrayList<>(other);String engine="category and price matching";
  try{
   var payload=json.writeValueAsString(Map.of("query",p.title+" "+p.material+" "+p.description,"candidates",candidates));
   var req=HttpRequest.newBuilder(URI.create(aiUrl+"/rank")).timeout(Duration.ofSeconds(2)).header("Content-Type","application/json").POST(HttpRequest.BodyPublishers.ofString(payload)).build();
   var res=HttpClient.newBuilder().connectTimeout(Duration.ofMillis(700)).build().send(req,HttpResponse.BodyHandlers.ofString());
   if(res.statusCode()==200){List<Long> order=new ArrayList<>();for(var n:json.readTree(res.body()).get("ids"))order.add(n.asLong());ranked.sort(Comparator.comparingInt(x->{int a=order.indexOf(x.id);return a<0?Integer.MAX_VALUE:a;}));engine="TF-IDF cosine similarity";}
  }catch(Exception ignored){ranked.sort(Comparator.comparing(x->x.price.subtract(p.price).abs()));}
  return Map.of("medianPrice",median,"comparisonCount",prices.size(),"alternatives",ranked.stream().limit(3).map(this::view).toList(),"engine",engine,"reason","Same category; ranked by available similarity signals.","transparency",transparency(p));
 }
 @PostMapping("/claims/check") public Map<String,Object> claims(@RequestBody Map<String,Object> m){
  String text=field(m,"claim",3000,true).toLowerCase(Locale.ROOT),evidence=str(m,"evidence");
  List<String> flags=new ArrayList<>();for(String s:List.of("100% green","carbon neutral","zero impact","eco-friendly","biodegradable","sustainable","organic","recyclable"))if(text.contains(s))flags.add("Substantiate '"+s+"' with specific evidence.");
  return Map.of("flags",flags,"evidenceProvided",!evidence.isBlank(),"note","Heuristic wording check only. It does not verify a certification or guarantee environmental impact.");
 }
 List<CartEntry> cartRows(Long uid){return em.createQuery("from CartEntry c where c.accountId=:u order by c.id",CartEntry.class).setParameter("u",uid).getResultList();}
 @GetMapping("/cart") public List<Map<String,Object>> cart(HttpServletRequest r){return cartRows(user(r).id).stream().map(c->Map.<String,Object>of("product",view(product(c.productId)),"quantity",c.quantity)).toList();}
 @PutMapping("/cart/{id}") public Map<String,Object> updateCart(HttpServletRequest r,@PathVariable Long id,@RequestBody Map<String,Object> m){
  Account a=user(r);Product p=product(id);int qty;try{qty=Integer.parseInt(str(m,"quantity"));}catch(Exception e){throw bad("Invalid quantity");}
  var rows=em.createQuery("from CartEntry c where c.accountId=:u and c.productId=:p",CartEntry.class).setParameter("u",a.id).setParameter("p",id).getResultList();
  if(qty==0){rows.forEach(em::remove);return Map.of("ok",true);}
  if(qty<0||qty>p.quantity||!p.active||p.sellerId.equals(a.id))throw bad("Unavailable quantity or own product.");
  CartEntry c=rows.isEmpty()?new CartEntry():rows.getFirst();c.accountId=a.id;c.productId=id;c.quantity=qty;if(c.id==null)em.persist(c);return Map.of("ok",true);
 }
 @PostMapping("/checkout") public Map<String,Object> checkout(HttpServletRequest r,@RequestBody Map<String,Object> m)throws Exception {
  Account a=user(r);em.lock(a,LockModeType.PESSIMISTIC_WRITE);String key=field(m,"requestKey",100,true);
  var existing=em.createQuery("from Purchase p where p.accountId=:u and p.requestKey=:k",Purchase.class).setParameter("u",a.id).setParameter("k",key).getResultList();if(!existing.isEmpty())return order(existing.getFirst());
  List<CartEntry> rows=cartRows(a.id);if(rows.isEmpty())throw bad("Your cart is empty.");rows.sort(Comparator.comparing(c->c.productId));
  BigDecimal total=BigDecimal.ZERO;List<Map<String,Object>> items=new ArrayList<>();
  for(CartEntry c:rows){Product p=lock(c.productId);if(!p.active||p.quantity<c.quantity||p.sellerId.equals(a.id))throw bad(p.title+" is no longer available in that quantity.");
   BigDecimal line=p.price.multiply(BigDecimal.valueOf(c.quantity));total=total.add(line);p.quantity-=c.quantity;event(p,"PURCHASED","Quantity purchased: "+c.quantity+" (demo checkout)");items.add(Map.of("id",p.id,"title",p.title,"price",p.price,"quantity",c.quantity));em.remove(c);}
  Purchase o=new Purchase();o.accountId=a.id;o.requestKey=key;o.total=total;o.snapshot=json.writeValueAsString(items);em.persist(o);return order(o);
 }
 Map<String,Object> order(Purchase p){try{return Map.of("id",p.id,"total",p.total,"status",p.status,"createdAt",p.createdAt,"items",json.readTree(p.snapshot));}catch(Exception e){throw new IllegalStateException(e);}}
 @GetMapping("/orders") public List<Map<String,Object>> orders(HttpServletRequest r){return em.createQuery("from Purchase p where p.accountId=:u order by p.createdAt desc",Purchase.class).setParameter("u",user(r).id).getResultList().stream().map(this::order).toList();}
 @GetMapping("/favorites") public List<Map<String,Object>> favorites(HttpServletRequest r){return em.createQuery("from Favorite f where f.accountId=:u",Favorite.class).setParameter("u",user(r).id).getResultList().stream().map(f->view(product(f.productId))).toList();}
 @PutMapping("/favorites/{id}") public Map<String,Object> favorite(HttpServletRequest r,@PathVariable Long id){Long uid=user(r).id;product(id);var fs=em.createQuery("from Favorite f where f.accountId=:u and f.productId=:p",Favorite.class).setParameter("u",uid).setParameter("p",id).getResultList();if(fs.isEmpty()){Favorite f=new Favorite();f.accountId=uid;f.productId=id;em.persist(f);return Map.of("saved",true);}fs.forEach(em::remove);return Map.of("saved",false);}
 @PostMapping("/exchange") public Map<String,Object> offer(HttpServletRequest r,@RequestBody Map<String,Object> m){
  Long uid=user(r).id;Product a=product(id(m,"offeredId")),b=product(id(m,"requestedId"));if(!uid.equals(a.sellerId)||uid.equals(b.sellerId)||!a.active||!b.active||a.quantity<1||b.quantity<1)throw bad("Select your available item and another seller's available item.");
  Offer o=new Offer();o.senderId=uid;o.recipientId=b.sellerId;o.offeredId=a.id;o.requestedId=b.id;o.message=field(m,"message",1000,false);em.persist(o);return offerView(o);}
 Map<String,Object> offerView(Offer o){return Map.of("id",o.id,"senderId",o.senderId,"recipientId",o.recipientId,"offered",view(product(o.offeredId)),"requested",view(product(o.requestedId)),"message",o.message,"status",o.status,"createdAt",o.createdAt);}
 @GetMapping("/exchange") public List<Map<String,Object>> offers(HttpServletRequest r){return em.createQuery("from Offer o where o.senderId=:u or o.recipientId=:u order by o.createdAt desc",Offer.class).setParameter("u",user(r).id).getResultList().stream().map(this::offerView).toList();}
 @PostMapping("/exchange/{id}/decision") public Map<String,Object> decision(HttpServletRequest r,@PathVariable Long id,@RequestBody Map<String,Object> m){
  Long uid=user(r).id;Offer o=em.find(Offer.class,id,LockModeType.PESSIMISTIC_WRITE);if(o==null)throw bad("Offer not found.");if(!"PENDING".equals(o.status))throw bad("This offer is no longer pending.");String action=str(m,"action");
  if(action.equals("CANCEL")&&uid.equals(o.senderId))o.status="CANCELLED";else if(uid.equals(o.recipientId)&&action.equals("REJECT"))o.status="REJECTED";else if(uid.equals(o.recipientId)&&action.equals("ACCEPT")){
   Product first=lock(Math.min(o.offeredId,o.requestedId)),second=lock(Math.max(o.offeredId,o.requestedId));if(!first.active||!second.active||first.quantity<1||second.quantity<1)throw bad("One item is no longer available.");
   first.quantity--;second.quantity--;event(first,"EXCHANGED","Exchange confirmed (one item)");event(second,"EXCHANGED","Exchange confirmed (one item)");o.status="ACCEPTED";
  }else throw forbidden();return offerView(o);}
 @GetMapping("/products/{id}/reviews") public List<Map<String,Object>> reviews(@PathVariable Long id){product(id);return em.createQuery("from Review r where r.productId=:p order by r.createdAt desc",Review.class).setParameter("p",id).getResultList().stream().map(r->Map.<String,Object>of("id",r.id,"name",em.find(Account.class,r.accountId).name,"rating",r.rating,"comment",r.comment,"createdAt",r.createdAt)).toList();}
 @PostMapping("/products/{id}/reviews") public Map<String,Object> review(HttpServletRequest req,@PathVariable Long id,@RequestBody Map<String,Object> m)throws Exception{
  Long uid=user(req).id;product(id);boolean purchased=false;
  for(Purchase o:em.createQuery("from Purchase p where p.accountId=:u",Purchase.class).setParameter("u",uid).getResultList())for(var n:json.readTree(o.snapshot))if(n.get("id").asLong()==id)purchased=true;
  if(!purchased)throw forbidden();int n;try{n=Integer.parseInt(str(m,"rating"));}catch(Exception e){throw bad("Invalid rating");}if(n<1||n>5)throw bad("Rating must be 1–5.");
  var rows=em.createQuery("from Review r where r.accountId=:u and r.productId=:p",Review.class).setParameter("u",uid).setParameter("p",id).getResultList();Review rev=rows.isEmpty()?new Review():rows.getFirst();rev.accountId=uid;rev.productId=id;rev.rating=n;rev.comment=field(m,"comment",1200,true);if(rev.id==null)em.persist(rev);return Map.of("ok",true);
 }
}
