package com.seatlock.entity;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.math.BigDecimal;
@Entity @Table(name="bookings")
public class Booking {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false,unique=true) private String reference;
 @ManyToOne(optional=false) private User user;
 @ManyToOne(optional=false) private Event event;
 @Column(nullable=false) private BigDecimal total;
 @Column(nullable=false) private String status="CONFIRMED";
 private String paymentMethod;
 private LocalDateTime createdAt=LocalDateTime.now();
 public Booking(){} public Booking(String ref,User u,Event e,BigDecimal total,String method){reference=ref;user=u;event=e;this.total=total;paymentMethod=method;}
 public Long getId(){return id;} public String getReference(){return reference;} public User getUser(){return user;}
 public Event getEvent(){return event;} public BigDecimal getTotal(){return total;} public String getStatus(){return status;}
 public String getPaymentMethod(){return paymentMethod;} public LocalDateTime getCreatedAt(){return createdAt;}
}
