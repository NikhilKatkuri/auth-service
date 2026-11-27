package com.authentication.authservice.controller;

import com.authentication.authservice.Dto.RegisterRequest;
import com.authentication.authservice.model.User;
import com.authentication.authservice.service.AuthService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/signup")
    public Map<String, String> Signup(@RequestBody RegisterRequest request) {

        User u = authService.signup(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(Map.of(
                "id", u.getId(), "email", u.getEmail(), "message", "User registered successfully"
        )).getBody();
    }

    @PostMapping("/signin")
    public Map<String,String> signin(@RequestBody RegisterRequest request){
        User u = authService.signin(request);
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(Map.of(
                "id", u.getId(), "email", u.getEmail(), "message", "Welcome back" + u.getUsername()+"!"
        )).getBody();
    }

}
