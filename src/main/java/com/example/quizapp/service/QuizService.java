package com.example.quizapp.service;

import com.example.quizapp.model.Quiz;
import com.example.quizapp.model.Result;
import com.example.quizapp.repository.QuizRepository;
import com.example.quizapp.repository.ResultRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class QuizService {
    private final QuizRepository quizRepository;
    private final ResultRepository resultRepository;

    public QuizService(QuizRepository quizRepository, ResultRepository resultRepository) {
        this.quizRepository = quizRepository;
        this.resultRepository = resultRepository;
    }

    public List<Quiz> findAll() { return quizRepository.findAll(); }
    public Optional<Quiz> findById(Long id) { return quizRepository.findById(id); }
    public Quiz save(Quiz q) { return quizRepository.save(q); }

    public Result saveResult(Result r) { return resultRepository.save(r); }
}
