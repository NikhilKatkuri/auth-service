package com.authentication.authservice.service;

import com.authentication.authservice.Dto.RegisterRequest;
import com.authentication.authservice.model.User;
import com.authentication.authservice.repository.UserRepository;
import org.springframework.dao.DataAccessException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public User signup(RegisterRequest request) {
       try {
           if (request.getEmail() == null || request.getEmail().isBlank()
                   || request.getPassword() == null || request.getPassword().isBlank() || request.getUserName() == null || request.getUserName().isBlank()) {
               throw new IllegalArgumentException("Email, password and username are required");
           }

           if (userRepository.findByEmail(request.getEmail()).isPresent()) {
               throw new IllegalArgumentException("Email already exists");
           }

           if(userRepository.findByUsername(request.getUserName()).isPresent()){
               throw new IllegalArgumentException("Username already exists");

           }

           User u = new User();
           u.setUsername(request.getUserName());
           u.setEmail(request.getEmail());
           u.setPasswordHash(passwordEncoder.encode(request.getPassword()));

           return userRepository.save(u);
       } catch (DataAccessException ex){
           throw new IllegalStateException("Database unavailable. Please try again later.");
       }
    }

    public User signin(RegisterRequest request) {
        try {
            if (request.getEmail() == null || request.getEmail().isBlank()
                    || request.getPassword() == null || request.getPassword().isBlank()) {
                throw new IllegalArgumentException("Email and password are required");
            }

            Optional<User> optionalUser = userRepository.findByEmail(request.getEmail());
            if (optionalUser.isEmpty()) {
                throw new IllegalArgumentException("Email not exists");
            }

            User user = optionalUser.get();
            if (!passwordEncoder.matches(request.getPassword(), user.getPasswordHash())) {
                throw new IllegalArgumentException("Invalid password");
            }

            return user;
        } catch (DataAccessException ex){
            throw new IllegalStateException("Database unavailable. Please try again later.");
        }
    }

}
