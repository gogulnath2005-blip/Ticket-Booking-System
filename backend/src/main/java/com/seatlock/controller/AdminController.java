package com.seatlock.controller;
import com.seatlock.service.AdminService; import com.seatlock.service.EventService; import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/admin")
public class AdminController {
 private final AdminService admin; private final EventService events;
 public AdminController(AdminService a,EventService e){admin=a;events=e;}
 @GetMapping("/dashboard") public Object dashboard(){return admin.dashboard();}
 @GetMapping("/events") public Object events(){return events.all();}
 @GetMapping("/bookings") public Object bookings(){return admin.dashboard();}
}
