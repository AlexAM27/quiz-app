package com.mak.quiz.dto.answer;

import lombok.Data;

@Data
public class AnswerRequest {
    private String answer;
    private Boolean isCorrect;
}
