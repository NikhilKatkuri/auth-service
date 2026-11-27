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
    public ResponseEntity<Map<String, String>> Signup(@RequestBody RegisterRequest request) {

       try {
           User u = authService.signup(request);
           return ResponseEntity.status(HttpStatus.CREATED).body(Map.of(
                   "id", u.getId(), "email", u.getEmail(), "message", "User registered successfully"
           ));
       } catch (IllegalArgumentException e){
           return  ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of("error",e.getMessage()));
       } catch (IllegalStateException e){
           return  ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of("error",e.getMessage()));
       }
    }

    @PostMapping("/signin")
    public ResponseEntity<Map<String, String>> signin(@RequestBody RegisterRequest request){
        try {
            User u = authService.signin(request);
            return ResponseEntity.status(HttpStatus.OK).body(Map.of(
                    "id", u.getId(), "email", u.getEmail(), "message", "Welcome back" + u.getUsername()+"!"
            ));
        } catch (IllegalArgumentException e){
            return  ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("error",e.getMessage()));
        } catch (IllegalStateException e){
            return  ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of("error",e.getMessage()));
        }
    }

}
