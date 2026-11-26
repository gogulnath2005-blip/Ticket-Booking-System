package com.seatlock.service;
import com.seatlock.repository.*; import org.springframework.stereotype.Service; import java.util.*;
@Service
public class AdminService {
 private final EventRepository events; private final BookingRepository bookings;
 public AdminService(EventRepository e,BookingRepository b){events=e;bookings=b;}
 public Map<String,Object> dashboard(){return Map.of("events",events.count(),"bookings",bookings.count(),"revenue",bookings.findAll().stream().mapToDouble(b->b.getTotal().doubleValue()).sum());}
}
