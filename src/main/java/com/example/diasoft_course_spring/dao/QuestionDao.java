package com.example.diasoft_course_spring.dao;

import com.example.diasoft_course_spring.domain.Question;

import java.util.List;

public interface QuestionDao {
    List<Question> findAll();
    Question findById(int id);
}
