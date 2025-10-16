package com.example.jenkins_demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealthController {

    @GetMapping("/health")
    public String health() {
        return "{\"status\":\"ok, working devops project\"}";
    }

    @GetMapping("/")
    public String home() {
        return "<html><body><h1>Welcome to Jenkins CI/CD Demo!</h1></body></html>";
    }
}

