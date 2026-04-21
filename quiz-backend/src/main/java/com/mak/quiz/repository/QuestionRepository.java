package com.mak.quiz.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mak.quiz.entity.Question;

public interface QuestionRepository extends JpaRepository<Question, Long> {
    
}
