
package com.eexample.onlinequiz.dto;

public record QuizResultDTO(

    int totalQuestions,
    int correctAnswers,
    int wrongAnswers,
    int unanswered,
    double percentage

) {
}
