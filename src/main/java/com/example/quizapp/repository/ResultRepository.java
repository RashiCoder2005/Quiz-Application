package com.example.quizapp.repository;

import com.example.quizapp.model.Result;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ResultRepository extends JpaRepository<Result, Long> {
    List<Result> findByUsername(String username);
}
