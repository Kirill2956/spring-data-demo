package com.example.springdatabasicdemo.presentation.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    @GetMapping("/test")
    public String test() {
        return "Application is running!";
    }
    
    @GetMapping("/")
    public String home() {
        return "Shop Management System API is running!";
    }
}

