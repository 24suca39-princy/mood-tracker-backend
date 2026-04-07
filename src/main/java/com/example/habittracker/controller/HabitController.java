package com.example.habittracker.controller;

import com.example.habittracker.entity.HabitEntry;
import com.example.habittracker.service.HabitService;
import java.util.List;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/habits")
public class HabitController {

    private final HabitService habitService;

    public HabitController(HabitService habitService) {
        this.habitService = habitService;
    }

    @PostMapping
    public ResponseEntity<HabitEntry> createHabit(@RequestBody HabitEntry habit) {
        HabitEntry created = habitService.createHabit(habit);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping
    public ResponseEntity<List<HabitEntry>> getAllHabits() {
        return ResponseEntity.ok(habitService.getAllHabits());
    }

    @GetMapping("/stats")
    public ResponseEntity<Map<String, Long>> getHabitStats(@RequestParam(required = false) String mood) {
        if (mood == null || mood.isBlank()) {
            return ResponseEntity.ok(habitService.getAllStats());
        }
        return ResponseEntity.ok(habitService.getStatsByMood(mood));
    }

    @GetMapping("/{id}")
    public ResponseEntity<HabitEntry> getHabitById(@PathVariable Long id) {
        return ResponseEntity.ok(habitService.getHabitById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<HabitEntry> updateHabit(@PathVariable Long id, @RequestBody HabitEntry updatedHabit) {
        return ResponseEntity.ok(habitService.updateHabit(id, updatedHabit));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteHabit(@PathVariable Long id) {
        habitService.deleteHabit(id);
        return ResponseEntity.noContent().build();
    }
}
