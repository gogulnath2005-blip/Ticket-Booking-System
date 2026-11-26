package com.seatlock.controller;
import com.seatlock.dto.Requests; import com.seatlock.entity.Booking; import com.seatlock.service.BookingService;
import org.springframework.web.bind.annotation.*; import java.util.*;
@RestController @RequestMapping("/api/bookings")
public class BookingController {
 private final BookingService service; public BookingController(BookingService s){service=s;}
 @PostMapping("/confirm") public Map<String,Object> confirm(@RequestBody Requests.Confirm r){Booking b=service.confirm(r.token(),r.userId(),r.paymentMethod());
  return Map.of("id",b.getId(),"reference",b.getReference(),"total",b.getTotal(),"status",b.getStatus());}
 @GetMapping("/user/{userId}") public List<Booking> byUser(@PathVariable Long userId){return service.byUser(userId);}
 @GetMapping("/{id}") public Optional<Booking> get(@PathVariable Long id){return Optional.empty();}
}
