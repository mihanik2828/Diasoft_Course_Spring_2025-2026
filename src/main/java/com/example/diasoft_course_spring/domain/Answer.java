package com.example.diasoft_course_spring.domain;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Answer {
    private final String text;
    private final boolean correct;
}