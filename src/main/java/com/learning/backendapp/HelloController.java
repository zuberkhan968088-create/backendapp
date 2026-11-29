package com.learning.backendapp;

import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/user/{name}")
    public Map<String, Object> user(@PathVariable String name) {

        return Map.of(
                "name", name,
                "role", "Backend Developer",
                "city", "Bengaluru",
                "experience", 1
        );
    }
}