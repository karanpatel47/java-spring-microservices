package com.quiz.services;

import com.quiz.entities.Question;
import com.quiz.entities.Quiz;
import com.quiz.repositories.QuizRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class QuizServiceImple implements QuizService {
    private QuizRepository repository;
    private QuestionClient questionClient;

    public QuizServiceImple(QuestionClient questionClient, QuizRepository repository) {
        this.questionClient = questionClient;
        this.repository = repository;
    }

    public Quiz add(Quiz quiz) {
       return repository.save(quiz);
    }

    @Override
    public List<Quiz> get() {
        List<Quiz> quizzes = repository.findAll();
       List<Quiz> NewQuizList = quizzes.stream().map(quiz -> {
            quiz.setQuestions(questionClient.getQuestionsofQuiz(quiz.getId()));
            return quiz;
        }).collect(Collectors.toList());

       return NewQuizList;
    }

    @Override
    public Quiz get(Long id) {
        Quiz quiz = repository.findById(id).orElseThrow(()->new RuntimeException("Quiz not found"));
        quiz.setQuestions(questionClient.getQuestionsofQuiz(quiz.getId()));
        return quiz;
    }
}
