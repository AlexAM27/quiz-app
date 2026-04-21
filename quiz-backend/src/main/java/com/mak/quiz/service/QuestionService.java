package com.mak.quiz.service;

import java.util.List;

import org.apache.tomcat.util.buf.B2CConverter;
import org.springframework.stereotype.Service;

import com.mak.quiz.dto.answer.AnswerResponse;
import com.mak.quiz.dto.question.QuestionRequest;
import com.mak.quiz.dto.question.QuestionResponse;
import com.mak.quiz.entity.Answer;
import com.mak.quiz.entity.Question;
import com.mak.quiz.repository.AnswerRepository;
import com.mak.quiz.repository.QuestionRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class QuestionService {
    
    private QuestionRepository questionRepository;
    private AnswerRepository answerRepository;

    public QuestionResponse createQuestion(QuestionRequest questionRequest) {
        Question questionEntity = new Question();
        questionEntity.setQuestion(questionRequest.getQuestion());
        Question savedQuestion = questionRepository.save(questionEntity);

        List<Answer> answers = questionRequest.getAnswers().stream().map(answerRequest -> {
            Answer answer = new Answer();
            answer.setQuestion(savedQuestion);
            answer.setAnswer(answerRequest.getAnswer());
            answer.setIsCorrect(answerRequest.getIsCorrect());
            return answer;
        }).toList();

        List<Answer> savedAnswers = answerRepository.saveAll(answers);

        List<AnswerResponse> answerResponses = savedAnswers.stream().map(AnswerResponse::new).toList();

        return new QuestionResponse(savedQuestion.getId(), savedQuestion.getQuestion(), answerResponses);
    }
}
