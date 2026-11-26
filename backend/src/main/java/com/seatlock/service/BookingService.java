package com.seatlock.service;
import com.seatlock.entity.*; import com.seatlock.repository.*; import com.seatlock.exception.ApiException;
import org.springframework.http.HttpStatus; import org.springframework.stereotype.Service; import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime; import java.math.BigDecimal; import java.util.*;
@Service
public class BookingService {
 private final SeatLockRepository locks; private final BookingRepository bookings; private final BookingSeatRepository bookingSeats;
 private final UserRepository users; private final SeatRepository seats;
 public BookingService(SeatLockRepository l,BookingRepository b,BookingSeatRepository bs,UserRepository u,SeatRepository s){locks=l;bookings=b;bookingSeats=bs;users=u;seats=s;}
 @Transactional
 public Booking confirm(String token,Long userId,String method){
  SeatLock first=locks.findByToken(token).orElseThrow(()->new ApiException("Seat lock expired or missing",HttpStatus.CONFLICT));
  List<SeatLock> owned=locks.findAll().stream().filter(l->l.getToken().equals(token)).toList();
  if(!first.getUser().getId().equals(userId))throw new ApiException("Lock owner mismatch",HttpStatus.FORBIDDEN);
  if(first.getExpiresAt().isBefore(LocalDateTime.now())){locks.delete(first);throw new ApiException("Seat lock expired",HttpStatus.CONFLICT);}
  Seat seat=seats.findById(first.getSeat().getId()).orElseThrow();
  BigDecimal price=switch(seat.getCategory()){case "VIP"->first.getEvent().getVipPrice();case "PREMIUM"->first.getEvent().getPremiumPrice();default->first.getEvent().getRegularPrice();};
  Booking booking=bookings.save(new Booking("SL-"+UUID.randomUUID().toString().substring(0,8).toUpperCase(),first.getUser(),first.getEvent(),price,method));
  bookingSeats.save(new BookingSeat(booking,first.getEvent(),seat)); locks.delete(first); return booking;
 }
 public List<Booking> byUser(Long id){return bookings.findByUserIdOrderByCreatedAtDesc(id);}
}
