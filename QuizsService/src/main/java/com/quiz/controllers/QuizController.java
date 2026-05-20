package com.quiz.controllers;

import com.quiz.entities.Quiz;
import com.quiz.services.QuizService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/quiz")
public class QuizController {
    private QuizService service;

    public QuizController(QuizService service) {
        this.service = service;
    }
    @PostMapping
    public Quiz create(@RequestBody Quiz quiz){
        return service.add(quiz);
    }
    @GetMapping
    public List<Quiz> getAll(){
        return service.get();
    }
    @GetMapping("/{id}")
    public Quiz getOne(@PathVariable Long id){
        return service.get(id);
    }
}
