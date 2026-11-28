package com.eexample.onlinequiz.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.eexample.onlinequiz.entity.Quiz;
import com.eexample.onlinequiz.repository.QuizRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class QuizService {

    private final QuizRepository quizRepository = null;

    public Quiz createQuiz(Quiz quiz) {

        return quizRepository.save(quiz);
    }

    public List<Quiz> getAllQuizzes() {

        return quizRepository.findAll();
    }

    public List<Quiz> getActiveQuizzes() {

        return quizRepository.findByActiveTrue();
    }

    public Quiz getQuizById(Long quizId) {

        return quizRepository.findById(quizId)
                .orElseThrow(() ->
                        new RuntimeException("Quiz not found"));
    }

    public List<Quiz> searchQuiz(String title) {

        return quizRepository
                .findByTitleContainingIgnoreCase(title);
    }

    public Quiz updateQuiz(Long quizId, Quiz updatedQuiz) {

        Quiz quiz = getQuizById(quizId);
        quiz.setDescription(updatedQuiz.getDescription());
        quiz.setDurationMinutes(
                updatedQuiz.getDurationMinutes());
        quiz.setActive(updatedQuiz.isActive());

        return quizRepository.save(quiz);
    }

    public void deleteQuiz(Long quizId) {

        quizRepository.deleteById(quizId);
    }
}