package com.learning.backendapp;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class GameController {

    @GetMapping("/game/player")
    public Map<String, Object> player() {

        return Map.of(
                "name", "Zuber",
                "level", 1,
                "coins", 100
        );
    }
}