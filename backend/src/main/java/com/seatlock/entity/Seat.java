package com.seatlock.entity;
import jakarta.persistence.*;
@Entity @Table(name="seats", uniqueConstraints=@UniqueConstraint(columnNames={"event_id","row_label","seat_number"}))
public class Seat {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(optional=false,fetch=FetchType.LAZY) @JoinColumn(name="event_id") private Event event;
 @Column(name="row_label",nullable=false) private String rowLabel;
 @Column(name="seat_number",nullable=false) private int seatNumber;
 @Column(nullable=false) private String category;
 public Seat(){} public Seat(Event e,String r,int n,String c){event=e;rowLabel=r;seatNumber=n;category=c;}
 public Long getId(){return id;} public Event getEvent(){return event;} public String getRowLabel(){return rowLabel;}
 public int getSeatNumber(){return seatNumber;} public String getCategory(){return category;}
}
