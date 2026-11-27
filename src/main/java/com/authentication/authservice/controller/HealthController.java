package com.authentication.authservice.controller;

import  org.springframework.web.bind.annotation.RestController;
import  org.springframework.web.bind.annotation.RequestMapping;
import  org.springframework.web.bind.annotation.GetMapping;

import  java.util.Map;

@RestController
@RequestMapping("/api/health")

public class HealthController {
    @GetMapping
    public Map<String,String> health(){
        return  Map.of("Status","Up","service","auth-service");
    }
}
