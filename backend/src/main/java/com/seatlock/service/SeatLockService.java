package com.seatlock.service;
import com.seatlock.entity.*; import com.seatlock.repository.*; import com.seatlock.exception.ApiException;
import org.springframework.http.HttpStatus; import org.springframework.stereotype.Service; import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime; import java.util.*;
@Service
public class SeatLockService {
 private final SeatRepository seats; private final EventRepository events; private final UserRepository users;
 private final SeatLockRepository locks; private final BookingSeatRepository booked;
 public SeatLockService(SeatRepository s,EventRepository e,UserRepository u,SeatLockRepository l,BookingSeatRepository b){seats=s;events=e;users=u;locks=l;booked=b;}
 @Transactional
 public List<SeatLock> lock(Long eventId,Long userId,List<Long> ids){
  Event event=events.findById(eventId).orElseThrow(()->new ApiException("Event not found",HttpStatus.NOT_FOUND));
  User user=users.findById(userId).orElseThrow(()->new ApiException("User not found",HttpStatus.NOT_FOUND));
  if(new HashSet<>(ids).size()!=ids.size())throw new ApiException("Duplicate seat in request",HttpStatus.BAD_REQUEST);
  List<SeatLock> result=new ArrayList<>();
  for(Long id:ids){
   Seat seat=seats.lockById(id).orElseThrow(()->new ApiException("Seat not found: "+id,HttpStatus.NOT_FOUND));
   if(!seat.getEvent().getId().equals(eventId))throw new ApiException("Seat belongs to another event",HttpStatus.BAD_REQUEST);
   if(booked.existsByEventIdAndSeatId(eventId,id))throw new ApiException("Seat already booked: "+id,HttpStatus.CONFLICT);
   Optional<SeatLock> active=locks.findActive(eventId,id,LocalDateTime.now());
   if(active.isPresent() && !active.get().getUser().getId().equals(userId))throw new ApiException("Seat temporarily unavailable: "+id,HttpStatus.CONFLICT);
   active.ifPresent(l->locks.delete(l));
   result.add(locks.save(new SeatLock(event,seat,user,UUID.randomUUID().toString(),LocalDateTime.now().plusMinutes(5))));
  }
  return result;
 }
 @Transactional
 public void release(String token,Long userId){
  SeatLock l=locks.findByToken(token).orElseThrow(()->new ApiException("Lock not found",HttpStatus.NOT_FOUND));
  if(!l.getUser().getId().equals(userId))throw new ApiException("Not your lock",HttpStatus.FORBIDDEN); locks.delete(l);
 }
}
