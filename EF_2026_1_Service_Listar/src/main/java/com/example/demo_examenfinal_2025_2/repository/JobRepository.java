package com.example.demo_examenfinal_2025_2.repository;

import com.example.demo_examenfinal_2025_2.entity.Job;
import org.springframework.data.jpa.repository.JpaRepository;

// Job usa id String (ej. "IT_PROG"), por eso el 2do generico es String
public interface JobRepository extends JpaRepository<Job, String> {
}
