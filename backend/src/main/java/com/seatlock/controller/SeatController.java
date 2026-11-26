package com.seatlock.controller;
import com.seatlock.dto.Requests; import com.seatlock.entity.*; import com.seatlock.repository.*; import com.seatlock.service.SeatLockService;
import jakarta.validation.Valid; import org.springframework.web.bind.annotation.*; import java.util.*;
@RestController @RequestMapping("/api")
public class SeatController {
 private final SeatRepository seats; private final BookingSeatRepository booked; private final SeatLockRepository locks; private final SeatLockService service;
 public SeatController(SeatRepository s,BookingSeatRepository b,SeatLockRepository l,SeatLockService x){seats=s;booked=b;locks=l;service=x;}
 @GetMapping("/events/{eventId}/seats") public List<Map<String,Object>> seats(@PathVariable Long eventId){
  return seats.findByEventId(eventId).stream().map(s->{Optional<SeatLock> l=locks.findActive(eventId,s.getId(),java.time.LocalDateTime.now());
   String status=booked.existsByEventIdAndSeatId(eventId,s.getId())?"BOOKED":l.isPresent()?"LOCKED":"AVAILABLE";
   return Map.<String,Object>of("id",s.getId(),"row",s.getRowLabel(),"number",s.getSeatNumber(),"category",s.getCategory(),"status",status,
    "expiresAt",l.map(x->x.getExpiresAt().toString()).orElse(""));}).toList();
 }
 @PostMapping("/seats/lock") public List<Map<String,Object>> lock(@Valid @RequestBody Requests.LockSeats r){
  return service.lock(r.eventId(),r.userId(),r.seatIds()).stream().map(l->Map.<String,Object>of("token",l.getToken(),"seatId",l.getSeat().getId(),"expiresAt",l.getExpiresAt().toString())).toList();
 }
 @DeleteMapping("/seats/lock/{token}") public Map<String,String> release(@PathVariable String token,@RequestParam Long userId){service.release(token,userId);return Map.of("message","Lock released");}
}
