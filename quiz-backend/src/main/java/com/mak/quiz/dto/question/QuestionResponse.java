package com.mak.quiz.dto.question;

import java.util.List;

import com.mak.quiz.dto.answer.AnswerResponse;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class QuestionResponse {
    private Long id;
    private String question;
    private List<AnswerResponse> answers;
}
