package com.example.quizapp.controller;

import com.example.quizapp.model.Quiz;
import com.example.quizapp.model.Result;
import com.example.quizapp.service.QuizService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class WebController {
    private final QuizService service;
    public WebController(QuizService service) { this.service = service; }

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("quizzes", service.findAll());
        return "index";
    }

    @GetMapping("/quiz/{id}")
    public String takeQuiz(@PathVariable Long id, Model model) {
        Quiz q = service.findById(id).orElse(null);
        model.addAttribute("quiz", q);
        return "quiz";
    }

    @PostMapping("/submit")
    public String submit(@RequestParam String username, @RequestParam Long quizId, @RequestParam int score, Model model) {
        Result r = new Result();
        r.setUsername(username);
        r.setQuizId(quizId);
        r.setScore(score);
        service.saveResult(r);
        model.addAttribute("result", r);
        return "result";
    }
}
