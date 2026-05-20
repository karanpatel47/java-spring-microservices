package com.question.services;

import com.question.entities.Question;
import com.question.repositories.QuestionRepository;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class QuestionServiceImple implements QuestionService{
    private QuestionRepository repository;

    public QuestionServiceImple(QuestionRepository repository) {
        this.repository = repository;
    }

    @Override
    public Question create(Question question) {
        return repository.save(question);
    }

    @Override
    public List<Question> get() {
        return repository.findAll();
    }

    @Override
    public Question getOnt(Long id) {
        return repository.findById(id).orElseThrow(()->new RuntimeException("Question not found"));
    }

    @Override
    public List<Question> findQuizById(Long quizId) {
        return repository.findByQuizId(quizId);
    }
}
