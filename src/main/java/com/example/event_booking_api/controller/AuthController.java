package com.example.event_booking_api.controller;

//Your custom classes
import com.example.event_booking_api.dto.AuthRequest;
import com.example.event_booking_api.dto.AuthResponse;
import com.example.event_booking_api.model.User;
import com.example.event_booking_api.repository.UserRepository;
import com.example.event_booking_api.service.JwtService;

//Spring Framework and Security
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:3000") // Allows React frontend to connect
public class AuthController {

 @Autowired
 private AuthenticationManager authenticationManager;
 @Autowired
 private UserRepository userRepository;
 @Autowired
 private PasswordEncoder passwordEncoder;
 @Autowired
 private JwtService jwtService;

 // User Registration
 @PostMapping("/register")
 public ResponseEntity<String> registerUser(@RequestBody User user) {
     if (userRepository.findByUsername(user.getUsername()).isPresent()) {
         return ResponseEntity.badRequest().body("Error: Username is already taken!");
     }
     user.setPassword(passwordEncoder.encode(user.getPassword()));
     userRepository.save(user);
     return ResponseEntity.ok("User registered successfully!");
 }

 // User Login
 @PostMapping("/login")
 public ResponseEntity<AuthResponse> authenticateAndGetToken(@RequestBody AuthRequest authRequest) {
     Authentication authentication = authenticationManager.authenticate(
             new UsernamePasswordAuthenticationToken(authRequest.username(), authRequest.password())
     );

     if (authentication.isAuthenticated()) {
         String token = jwtService.generateToken(authRequest.username());
         return ResponseEntity.ok(new AuthResponse(token));
     } else {
         throw new UsernameNotFoundException("Invalid user request!");
     }
 }
}