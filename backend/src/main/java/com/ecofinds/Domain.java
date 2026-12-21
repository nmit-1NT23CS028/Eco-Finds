package com.ecofinds;
import jakarta.persistence.*;
import java.time.Instant;
import java.math.BigDecimal;
public class Domain {
 @Entity(name="Account") @Table(name="accounts")
 public static class Account {
   @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
   @Column(nullable=false,unique=true) public String email;
   public String name; public String passwordHash; public String role="USER";
 }
 @Entity(name="Product") @Table(name="products")
 public static class Product {
   @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
   @Column(nullable=false) public Long sellerId;
   public String title,category,conditionLabel,image,location,material,brand;
   @Column(length=3000) public String description;
   @Column(length=1000) public String evidence;
   public BigDecimal price; public int quantity=1; public boolean active=true;
   public Instant createdAt=Instant.now();
 }
 @Entity(name="Lifecycle") @Table(name="lifecycle_events")
 public static class Lifecycle {
   @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
   public Long productId; public String type; @Column(length=1500) public String note;
   public Instant createdAt=Instant.now();
 }
 @Entity(name="CartEntry") @Table(name="cart_entries",uniqueConstraints=@UniqueConstraint(columnNames={"accountId","productId"}))
 public static class CartEntry {
   @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
   public Long accountId,productId; public int quantity;
 }
 @Entity(name="Purchase") @Table(name="purchases",uniqueConstraints=@UniqueConstraint(columnNames={"accountId","requestKey"}))
 public static class Purchase {
   @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
   public Long accountId; public String requestKey; public BigDecimal total; public String status="CONFIRMED";
   @Column(length=6000) public String snapshot;
   public Instant createdAt=Instant.now();
 }
 @Entity(name="Favorite") @Table(name="favorites",uniqueConstraints=@UniqueConstraint(columnNames={"accountId","productId"}))
 public static class Favorite {
   @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
   public Long accountId,productId;
 }
 @Entity(name="Offer") @Table(name="exchange_offers")
 public static class Offer {
   @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
   public Long senderId,recipientId,offeredId,requestedId;
   @Column(length=1000) public String message;
   public String status="PENDING"; public Instant createdAt=Instant.now();
 }
 @Entity(name="Review") @Table(name="reviews",uniqueConstraints=@UniqueConstraint(columnNames={"accountId","productId"}))
 public static class Review {
   @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
   public Long accountId,productId; public int rating; @Column(length=1200) public String comment;
   public Instant createdAt=Instant.now();
 }
}
