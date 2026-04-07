package com.example.habittracker.service;

import com.example.habittracker.entity.HabitEntry;
import com.example.habittracker.repository.HabitRepository;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Service;

@Service
public class HabitService {

    private final HabitRepository habitRepository;

    public HabitService(HabitRepository habitRepository) {
        this.habitRepository = habitRepository;
    }

    public HabitEntry createHabit(HabitEntry habit) {
        return habitRepository.save(habit);
    }

    public List<HabitEntry> getAllHabits() {
        return habitRepository.findAll();
    }

    public HabitEntry getHabitById(Long id) {
        return habitRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Habit not found with id: " + id));
    }

    public HabitEntry updateHabit(Long id, HabitEntry updatedHabit) {
        HabitEntry existing = getHabitById(id);
        existing.setName(updatedHabit.getName());
        existing.setDate(updatedHabit.getDate());
        existing.setMood(updatedHabit.getMood());
        existing.setNote(updatedHabit.getNote());
        return habitRepository.save(existing);
    }

    public void deleteHabit(Long id) {
        HabitEntry existing = getHabitById(id);
        habitRepository.delete(existing);
    }

    public Map<String, Long> getAllStats() {
        Map<String, Long> stats = new LinkedHashMap<>();
        for (Object[] row : habitRepository.countHabitsGroupedByMood()) {
            String mood = row[0] == null ? "UNKNOWN" : row[0].toString();
            Long count = ((Number) row[1]).longValue();
            stats.put(mood, count);
        }
        return stats;
    }

    public Map<String, Long> getStatsByMood(String mood) {
        String normalizedMood = mood == null ? "" : mood.trim();
        if (normalizedMood.isEmpty()) {
            return getAllStats();
        }

        long count = habitRepository.countByMoodIgnoreCase(normalizedMood);
        Map<String, Long> filteredStats = new LinkedHashMap<>();
        filteredStats.put(normalizedMood.toUpperCase(), count);
        return filteredStats;
    }
}
