package com.example.diasoft_course_spring.domain;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class Question {
    private final int id;
    private final String text;
    private final QuestionType type;
    private final List<Answer> answers;

//    public List<Answer> getAnswers() { return Collections.unmodifiableList(answers); }

    public boolean hasAnswers() {
        return !answers.isEmpty();
    }
}