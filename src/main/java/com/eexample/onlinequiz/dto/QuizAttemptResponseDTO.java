
package com.eexample.onlinequiz.dto;

import java.time.LocalDateTime;

import com.eexample.onlinequiz.entity.AttemptStatus;

public record QuizAttemptResponseDTO(

    Long attemptId,
    Long userId,
    String userName,
    Long quizId,
    String quizTitle,
    int totalQuestions,
    int correctAnswers,
    int wrongAnswers,
    int unanswered,
    double percentage,
    AttemptStatus status,
    LocalDateTime startedAt,
    LocalDateTime submittedAt

) {
}
