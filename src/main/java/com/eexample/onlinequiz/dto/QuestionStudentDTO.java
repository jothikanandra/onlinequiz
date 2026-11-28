
package com.eexample.onlinequiz.dto;

public record QuestionStudentDTO(

    Long id,
    String questionText,
    String optionA,
    String optionB,
    String optionC,
    String optionD

) {
}
