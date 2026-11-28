package com.learning.backendapp;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;

@RestController
public class HelloController {

    @GetMapping("/hello")
    public Map<String, String> hello() {

        return Map.of(
                "name", "Mohit",
                "role", "Backend Developer"
        );
    }
}