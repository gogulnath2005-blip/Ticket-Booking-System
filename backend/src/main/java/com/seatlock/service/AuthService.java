package com.seatlock.service;
import com.seatlock.dto.Requests; import com.seatlock.entity.User; import com.seatlock.repository.UserRepository; import com.seatlock.exception.ApiException;
import org.springframework.http.HttpStatus; import org.springframework.security.crypto.password.PasswordEncoder; import org.springframework.stereotype.Service;
@Service
public class AuthService {
 private final UserRepository users; private final PasswordEncoder encoder;
 public AuthService(UserRepository u,PasswordEncoder e){users=u;encoder=e;}
 public User register(Requests.Register r){if(users.findByEmail(r.email()).isPresent())throw new ApiException("Email already registered",HttpStatus.CONFLICT);
  return users.save(new User(r.fullName(),r.email(),encoder.encode(r.password())));}
 public User login(Requests.Login r){User u=users.findByEmail(r.email()).orElseThrow(()->new ApiException("Invalid email or password",HttpStatus.UNAUTHORIZED));
  if(!encoder.matches(r.password(),u.getPassword()))throw new ApiException("Invalid email or password",HttpStatus.UNAUTHORIZED);return u;}
}
