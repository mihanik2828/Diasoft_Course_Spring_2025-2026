package com.example.diasoft_course_spring.domain;

import lombok.Getter;

@Getter
public enum QuestionType {
    SINGLE_CHOICE("Single Choice"),
    MULTIPLE_CHOICE("Multiple Choice"),
    FREE_ANSWER("Free Answer");

    private final String displayName;

    QuestionType(String displayName) {
        this.displayName = displayName;
    }

}