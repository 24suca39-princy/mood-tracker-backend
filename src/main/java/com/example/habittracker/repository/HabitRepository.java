package com.example.habittracker.repository;

import com.example.habittracker.entity.HabitEntry;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface HabitRepository extends JpaRepository<HabitEntry, Long> {

	@Query("SELECT h.mood, COUNT(h) FROM HabitEntry h GROUP BY h.mood")
	List<Object[]> countHabitsGroupedByMood();

	long countByMoodIgnoreCase(String mood);
}
