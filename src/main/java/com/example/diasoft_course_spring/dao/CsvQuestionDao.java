package com.example.diasoft_course_spring.dao;

import com.example.diasoft_course_spring.domain.Question;
import com.example.diasoft_course_spring.util.CsvParser;

import java.util.List;

public class CsvQuestionDao implements QuestionDao {
    private final CsvParser csvParser;
    private final String csvResourcePath;
    private List<Question> questions;

    public CsvQuestionDao(CsvParser csvParser, String csvResourcePath) {
        this.csvParser = csvParser;
        this.csvResourcePath = csvResourcePath;
        loadQuestions();
    }

    private void loadQuestions() {
        this.questions = csvParser.parseQuestions(csvResourcePath);
    }

    @Override
    public List<Question> findAll() {
        return questions;
    }

    @Override
    public Question findById(int id) {
        return questions.stream()
                .filter(q -> q.getId() == id)
                .findFirst()
                .orElse(null);
    }
}