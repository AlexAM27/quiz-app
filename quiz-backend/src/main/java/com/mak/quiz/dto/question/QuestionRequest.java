package com.mak.quiz.dto.question;

import java.util.List;

import com.mak.quiz.dto.answer.AnswerRequest;

import lombok.Data;

@Data
public class QuestionRequest {
    private String question;
    private List<AnswerRequest> answers;
    
}
