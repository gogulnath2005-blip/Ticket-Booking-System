package com.seatlock.entity;
import jakarta.persistence.*;
import java.time.LocalDateTime;
@Entity @Table(name="users")
public class User {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false,unique=true) private String email;
 @Column(nullable=false) private String fullName;
 @Column(nullable=false) private String password;
 @Column(nullable=false) private String role="USER";
 private LocalDateTime createdAt=LocalDateTime.now();
 public User(){} public User(String fullName,String email,String password){this.fullName=fullName;this.email=email;this.password=password;}
 public Long getId(){return id;} public String getEmail(){return email;} public void setEmail(String v){email=v;}
 public String getFullName(){return fullName;} public void setFullName(String v){fullName=v;}
 public String getPassword(){return password;} public void setPassword(String v){password=v;}
 public String getRole(){return role;} public void setRole(String v){role=v;}
 public LocalDateTime getCreatedAt(){return createdAt;}
}
