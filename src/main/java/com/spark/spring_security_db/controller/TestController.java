package com.spark.spring_security_db.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class TestController {

    @GetMapping("/public")
    public String publicEndpoint() {
        return "Public endpoint accessible by everyone!";
    }

    @GetMapping("/user")
    public String userEndpoint() {
        return "Hello USER (API)";
    }

    @GetMapping("/admin")
    public String adminEndpoint() {
        return "Hello ADMIN (API)";
    }
}
