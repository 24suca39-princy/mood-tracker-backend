package com.example.habittracker.repository;

import com.example.habittracker.entity.HabitEntry;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HabitRepository extends JpaRepository<HabitEntry, Long> {
}
