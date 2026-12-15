package com.foodie.controller;
import com.foodie.model.User;
import com.foodie.repository.UserRepository;
import com.foodie.security.JwtService;
import jakarta.validation.constraints.*;
import org.springframework.http.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController @RequestMapping("/api/auth")
public class AuthController {
 private final UserRepository users; private final PasswordEncoder encoder; private final JwtService jwt;
 public AuthController(UserRepository u,PasswordEncoder e,JwtService j){users=u;encoder=e;jwt=j;}
 public record RegisterRequest(@NotBlank String name,@Email @NotBlank String email,@Size(min=6) String password){}
 public record LoginRequest(@Email @NotBlank String email,@NotBlank String password){}
 @PostMapping("/register") public ResponseEntity<?> register(@RequestBody RegisterRequest r){
  if(users.findByEmail(r.email().toLowerCase()).isPresent())return ResponseEntity.badRequest().body(Map.of("message","Email is already registered"));
  User u=new User();u.setName(r.name());u.setEmail(r.email().toLowerCase());u.setPassword(encoder.encode(r.password()));u.setRole("CUSTOMER");users.save(u);
  return ResponseEntity.status(HttpStatus.CREATED).body(payload(u));
 }
 @PostMapping("/login") public ResponseEntity<?> login(@RequestBody LoginRequest r){
  var u=users.findByEmail(r.email().toLowerCase());
  if(u.isEmpty()||!encoder.matches(r.password(),u.get().getPassword()))return ResponseEntity.status(401).body(Map.of("message","Invalid email or password"));
  return ResponseEntity.ok(payload(u.get()));
 }
 private Map<String,Object> payload(User u){return Map.of("token",jwt.generate(u.getEmail(),u.getRole()),"name",u.getName(),"email",u.getEmail(),"role",u.getRole());}
}
