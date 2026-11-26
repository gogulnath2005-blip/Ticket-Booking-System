package com.seatlock.controller;
import com.seatlock.entity.Event; import com.seatlock.service.EventService; import org.springframework.web.bind.annotation.*; import java.util.*;
@RestController @RequestMapping("/api/events")
public class EventController {
 private final EventService service; public EventController(EventService s){service=s;}
 @GetMapping public List<Event> all(){return service.all();}
 @GetMapping("/{id}") public Event get(@PathVariable Long id){return service.get(id);}
 @PostMapping public Event create(@RequestBody Event e){return service.save(e);}
 @PutMapping("/{id}") public Event update(@PathVariable Long id,@RequestBody Event e){service.get(id);return service.save(e);}
 @DeleteMapping("/{id}") public void delete(@PathVariable Long id){service.delete(id);}
}
