package com.seatlock.service;
import com.seatlock.entity.Event; import com.seatlock.repository.EventRepository; import com.seatlock.exception.ApiException;
import org.springframework.http.HttpStatus; import org.springframework.stereotype.Service; import java.util.*;
@Service
public class EventService {
 private final EventRepository repo; public EventService(EventRepository r){repo=r;}
 public List<Event> all(){return repo.findAll();}
 public Event get(Long id){return repo.findById(id).orElseThrow(()->new ApiException("Event not found",HttpStatus.NOT_FOUND));}
 public Event save(Event e){return repo.save(e);} public void delete(Long id){repo.delete(get(id));}
}
