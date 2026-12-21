package com.ecofinds;
import static com.ecofinds.Domain.*;
import jakarta.persistence.*;
import org.springframework.stereotype.Component;
import org.springframework.boot.CommandLineRunner;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import java.math.BigDecimal;
@Component
class Seed implements CommandLineRunner {
 @PersistenceContext EntityManager em;
 private final BCryptPasswordEncoder encoder;
 Seed(BCryptPasswordEncoder e){encoder=e;}
 @Override @Transactional public void run(String... args){
 if(em.createQuery("select count(a) from Account a",Long.class).getSingleResult()>0)return;
 Account seller=new Account();seller.name="The Reuse Studio";seller.email="seller@ecofinds.demo";seller.passwordHash=encoder.encode("EcoSeller123!");em.persist(seller);
 Account buyer=new Account();buyer.name="Eco Explorer";buyer.email="buyer@ecofinds.demo";buyer.passwordHash=encoder.encode("EcoBuyer123!");em.persist(buyer);
 add(seller,"Everyday steel bottle","Home & living","Like new","bottle","Stainless steel",649,4,"A simple reusable bottle for everyday adventures. Seller inspected for leaks and dents.","Seller reports stainless-steel body; reusable design.");
 add(seller,"The woven everyday bag","Fashion","Upcycled","tote","Woven material",499,3,"A warm-toned woven handbag, carefully cleaned and ready for a second life.","Seller reports a reused bag; no third-party certification.");
 add(seller,"Minimal wooden stool","Home & living","Pre-loved","chair","Wood",3499,1,"A simple pre-loved wooden stool with a timeless silhouette.","Seller inspected joints and seat.");
 add(seller,"Wireless studio headphones","Electronics","Refurbished","headphones","Mixed materials",2499,2,"Refurbished over-ear headphones for deep focus and everyday listening.","Seller reports audio and charging function tested.");
 add(seller,"Minimal ceramic mug","Home & living","Pre-loved","mug","Ceramic",349,4,"A warm-toned ceramic mug with timeless, understated design.","Seller inspected for visible cracks.");
 add(seller,"Second-life laptop","Electronics","Refurbished","laptop","Aluminium and electronics",18999,1,"Refurbished laptop intended for everyday study, browsing and productivity.","Seller reports functional keyboard, display and charging.");
 add(seller,"Pre-loved wardrobe layers","Fashion","Like new","linen","Mixed textiles",899,2,"Soft neutral clothing, selected for a versatile wardrobe and second use.","Seller reports washed and checked for defects.");
 add(seller,"Indoor greenery","Home & living","New","plant","Plant and ceramic",599,3,"A cheerful houseplant for a bright corner, with a simple pot.","Seller-provided care information.");
 add(buyer,"Weekend reading collection","Books","Pre-loved","books","Paper",450,1,"A thoughtfully curated small collection of books ready for another reader.","Seller checked binding and pages.");
 }
 void add(Account a,String title,String category,String condition,String image,String material,int price,int qty,String desc,String proof){
 Product p=new Product();p.sellerId=a.id;p.title=title;p.category=category;p.conditionLabel=condition;p.image="/images/"+image+".jpg";p.material=material;p.price=BigDecimal.valueOf(price);p.quantity=qty;p.description=desc;p.evidence=proof;p.location="Bengaluru";p.brand="Community collection";em.persist(p);
 Lifecycle l=new Lifecycle();l.productId=p.id;l.type="LISTED";l.note="Demo catalog — seller-provided information";em.persist(l);
 }
}
