package com.ciexample.test.controller;



import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class HelloController {

    @GetMapping("/api/hello")
    public Map<String, String> hello() {
        return Map.of(
                "message", "Hello from CI/CD Demo!",
                "version", "1.0"
        );
    }

    @GetMapping("/api/greet")
    public Map<String, String> greet() {
        return Map.of(
                "message", "Welcome to our CI/CD pipeline!",
                "developer", "ranjitha"
        );
    }
}

