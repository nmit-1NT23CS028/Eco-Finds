"""End-to-end API smoke test against a running *disposable* local database."""
import json, os, urllib.request, urllib.error, uuid
BASE=os.environ.get("ECO_URL","http://localhost:8080")+"/api"
def call(path, method="GET", body=None, token=None, expect=200):
    headers={"Content-Type":"application/json"}
    if token:headers["Authorization"]="Bearer "+token
    req=urllib.request.Request(BASE+path,data=json.dumps(body).encode() if body is not None else None,headers=headers,method=method)
    try:
        with urllib.request.urlopen(req,timeout=15) as response:
            code=response.status
            payload=json.load(response)
    except urllib.error.HTTPError as e:
        code=e.code
        payload=json.load(e)
    assert code==expect,(path,code,payload)
    return payload
assert call("/health")["status"]=="UP"
items=call("/products")["items"]
assert len(items)>0
email="qa-"+uuid.uuid4().hex+"@example.test"
buyer=call("/auth/register","POST",{"name":"QA Buyer","email":email,"password":"StrongDemo123!"})["token"]
seller_auth=call("/auth/login","POST",{"email":"seller@ecofinds.demo","password":"EcoSeller123!"})
seller=seller_auth["token"]
p=next(p for p in items if p["sellerId"]==seller_auth["user"]["id"])
assert call("/products/"+str(p["id"])+"/passport")["events"]
assert "alternatives" in call("/products/"+str(p["id"])+"/insights")
assert call("/favorites/"+str(p["id"]),"PUT",token=buyer)["saved"]
assert len(call("/favorites",token=buyer))==1
call("/cart/"+str(p["id"]),"PUT",{"quantity":1},buyer)
key=str(uuid.uuid4())
o=call("/checkout","POST",{"requestKey":key},buyer)
assert o["id"]==call("/checkout","POST",{"requestKey":key},buyer)["id"]
assert call("/cart",token=buyer)==[]
assert call("/products/"+str(p["id"])+"/reviews","POST",{"rating":5,"comment":"QA purchase review"},buyer)["ok"]
new=call("/seller/products","POST",{"title":"QA reusable item","category":"Home & living","condition":"Pre-loved","price":50,"quantity":2,"description":"A QA test listing for the circular marketplace.","material":"wood","location":"Bengaluru","evidence":"Seller inspection","image":"/images/chair.jpg"},buyer)
call("/seller/products/"+str(new["id"]),"PUT",{"title":"Not yours"},seller,403)
call("/seller/products/"+str(new["id"])+"/events","POST",{"type":"INSPECTED","note":"QA inspection"},buyer)
other=next(p for p in call("/products")["items"] if p["sellerId"]==seller_auth["user"]["id"] and p["quantity"]>0)
offer=call("/exchange","POST",{"offeredId":new["id"],"requestedId":other["id"],"message":"QA exchange"},buyer)
assert call("/exchange/"+str(offer["id"])+"/decision","POST",{"action":"ACCEPT"},seller)["status"]=="ACCEPTED"
assert call("/claims/check","POST",{"claim":"Our product is carbon neutral","evidence":""})["flags"]
assert call("/cart",expect=401)["message"]
print("PASS: health, registration, login, catalog, passport, insights, wishlist, checkout/idempotency, review, seller listing, ownership, lifecycle, exchange, claim checker, unauthorized access")
