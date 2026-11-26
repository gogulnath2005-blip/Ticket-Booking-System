package com.seatlock.entity;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.math.BigDecimal;
@Entity @Table(name="events")
public class Event {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false) private String title;
 @Column(length=2000) private String description;
 private String category; private String venue; private String city;
 private LocalDateTime eventDate;
 private String posterUrl;
 private BigDecimal vipPrice=new BigDecimal("500"), premiumPrice=new BigDecimal("350"), regularPrice=new BigDecimal("200");
 private boolean active=true;
 public Event(){} 
 public Long getId(){return id;} public String getTitle(){return title;} public void setTitle(String v){title=v;}
 public String getDescription(){return description;} public void setDescription(String v){description=v;}
 public String getCategory(){return category;} public void setCategory(String v){category=v;}
 public String getVenue(){return venue;} public void setVenue(String v){venue=v;}
 public String getCity(){return city;} public void setCity(String v){city=v;}
 public LocalDateTime getEventDate(){return eventDate;} public void setEventDate(LocalDateTime v){eventDate=v;}
 public String getPosterUrl(){return posterUrl;} public void setPosterUrl(String v){posterUrl=v;}
 public BigDecimal getVipPrice(){return vipPrice;} public void setVipPrice(BigDecimal v){vipPrice=v;}
 public BigDecimal getPremiumPrice(){return premiumPrice;} public void setPremiumPrice(BigDecimal v){premiumPrice=v;}
 public BigDecimal getRegularPrice(){return regularPrice;} public void setRegularPrice(BigDecimal v){regularPrice=v;}
 public boolean isActive(){return active;} public void setActive(boolean v){active=v;}
}
