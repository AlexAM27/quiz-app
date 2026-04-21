package com.mak.quiz.dto.answer;

import com.mak.quiz.entity.Answer;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AnswerResponse {
    private Long id;
    private String answer;
    private Boolean isCorrect;

    public AnswerResponse(Answer answer) {
        this.id = answer.getId();
        this.answer = answer.getAnswer();
        this.isCorrect = answer.getIsCorrect();
    }
}
