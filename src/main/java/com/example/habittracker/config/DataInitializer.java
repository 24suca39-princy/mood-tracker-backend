package com.example.habittracker.config;

import com.example.habittracker.entity.HabitEntry;
import com.example.habittracker.repository.HabitRepository;
import java.time.LocalDate;
import java.util.List;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner loadSampleHabits(HabitRepository habitRepository) {
        return args -> {
            if (habitRepository.count() == 0) {
                List<HabitEntry> sampleHabits = List.of(
                    new HabitEntry(null, "Morning Walk", LocalDate.now(), "HAPPY", "Walked for 20 minutes"),
                    new HabitEntry(null, "Read 10 Pages", LocalDate.now(), "TIRED", "Read before bed"),
                    new HabitEntry(null, "Meditation", LocalDate.now(), "STRESSED", "5-minute breathing session")
                );
                habitRepository.saveAll(sampleHabits);
            }
        };
    }
}
