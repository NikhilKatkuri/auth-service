package com.authentication.authservice.repository;

import com.authentication.authservice.model.User;
import org.springframework.data.mongodb.repository.MongoRepository;

import  java.util.Optional;

public interface UserRepository extends MongoRepository<User,String> {
    Optional<User> findByEmail(String email);
    Optional<User> findByUsername(String username);
}
