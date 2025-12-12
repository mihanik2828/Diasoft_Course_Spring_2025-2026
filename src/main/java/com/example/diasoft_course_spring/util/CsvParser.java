package com.example.diasoft_course_spring.util;

import com.example.diasoft_course_spring.domain.Answer;
import com.example.diasoft_course_spring.domain.Question;
import com.example.diasoft_course_spring.domain.QuestionType;
import org.springframework.core.io.ClassPathResource;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class CsvParser {

    public List<Question> parseQuestions(String resourcePath) {
        List<Question> questions = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(new ClassPathResource(resourcePath).getInputStream()))) {

            String line;
            while ((line = reader.readLine()) != null) {
                Question question = parseQuestionLine(line);
                if (question != null) {
                    questions.add(question);
                }
            }

        } catch (Exception e) {
            throw new RuntimeException("Error reading CSV resource: " + resourcePath, e);
        }

        return questions;
    }

    private Question parseQuestionLine(String line) {
        try {
            String[] parts = line.split(";");
            if (parts.length < 3) return null;

            int id = Integer.parseInt(parts[0].trim());
            String text = parts[1].trim();
            QuestionType type = QuestionType.valueOf(parts[2].trim().toUpperCase());

            List<Answer> answers = new ArrayList<>();
            if (parts.length > 3) {
                for (int i = 3; i < parts.length; i++) {
                    Answer answer = parseAnswer(parts[i]);
                    if (answer != null) {
                        answers.add(answer);
                    }
                }
            }

            return new Question(id, text, type, answers);
        } catch (Exception e) {
            System.err.println("Error parsing line: " + line);
            return null;
        }
    }

    private Answer parseAnswer(String answerStr) {
        try {
            String[] parts = answerStr.split(":");
            if (parts.length != 2) return null;

            String text = parts[0].trim();
            boolean isCorrect = Boolean.parseBoolean(parts[1].trim());

            return new Answer(text, isCorrect);
        } catch (Exception e) {
            return null;
        }
    }
}