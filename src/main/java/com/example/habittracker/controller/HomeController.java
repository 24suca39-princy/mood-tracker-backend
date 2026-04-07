package com.example.habittracker.controller;

import java.util.Map;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping("/")
    public ResponseEntity<Map<String, String>> home() {
        return ResponseEntity.ok(Map.of(
            "message", "Micro Habit Tracker API is running",
            "habitsEndpoint", "/api/habits",
            "h2Console", "/h2-console"
        ));
    }
}
