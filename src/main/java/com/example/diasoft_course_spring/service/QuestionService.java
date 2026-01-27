package com.example.diasoft_course_spring.service;

import com.example.diasoft_course_spring.domain.Question;

import java.util.List;

public interface QuestionService {
    List<Question> getAllQuestions();
    void displayQuestion(Question question);
    void displayAllQuestions();
}
