package com.seatlock.entity;
import jakarta.persistence.*;
import java.time.LocalDateTime;
@Entity @Table(name="seat_locks",indexes=@Index(columnList="event_id,seat_id,expires_at"))
public class SeatLock {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(optional=false) private Event event;
 @ManyToOne(optional=false) private Seat seat;
 @ManyToOne(optional=false) private User user;
 @Column(nullable=false,unique=true) private String token;
 @Column(nullable=false) private LocalDateTime expiresAt;
 public SeatLock(){} public SeatLock(Event e,Seat s,User u,String t,LocalDateTime x){event=e;seat=s;user=u;token=t;expiresAt=x;}
 public Long getId(){return id;} public Event getEvent(){return event;} public Seat getSeat(){return seat;}
 public User getUser(){return user;} public String getToken(){return token;} public LocalDateTime getExpiresAt(){return expiresAt;}
}
