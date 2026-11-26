package com.seatlock.entity;
import jakarta.persistence.*;
@Entity @Table(name="booking_seats",uniqueConstraints=@UniqueConstraint(columnNames={"event_id","seat_id"}))
public class BookingSeat {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(optional=false) private Booking booking;
 @ManyToOne(optional=false) @JoinColumn(name="event_id") private Event event;
 @ManyToOne(optional=false) private Seat seat;
 public BookingSeat(){} public BookingSeat(Booking b,Event e,Seat s){booking=b;event=e;seat=s;}
 public Long getId(){return id;} public Booking getBooking(){return booking;} public Seat getSeat(){return seat;}
}
