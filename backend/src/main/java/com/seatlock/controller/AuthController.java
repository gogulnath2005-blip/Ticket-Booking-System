package com.seatlock.controller;
import com.seatlock.dto.Requests; import com.seatlock.service.AuthService; import com.seatlock.entity.User;
import jakarta.validation.Valid; import org.springframework.web.bind.annotation.*; import java.util.Map;
@RestController @RequestMapping("/api/auth")
public class AuthController {
 private final AuthService service; public AuthController(AuthService s){service=s;}
 @PostMapping("/register") public Map<String,Object> register(@Valid @RequestBody Requests.Register r){return view(service.register(r));}
 @PostMapping("/login") public Map<String,Object> login(@Valid @RequestBody Requests.Login r){return view(service.login(r));}
 private Map<String,Object> view(User u){return Map.of("id",u.getId(),"name",u.getFullName(),"email",u.getEmail(),"role",u.getRole());}
}
