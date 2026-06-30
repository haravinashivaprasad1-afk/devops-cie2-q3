package com.cie2.q3;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class DevopsCie2Q3Application {

    public static void main(String[] args) {
        SpringApplication.run(DevopsCie2Q3Application.class, args);
    }

    @GetMapping("/")
    public String home() {
        return "<h1>CI/CD Pipeline - Kubernetes Deployment (Q3)</h1>";
    }
}
