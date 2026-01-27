package com.example.diasoft_course_spring.service.impl;

import com.example.diasoft_course_spring.dao.QuestionDao;
import com.example.diasoft_course_spring.domain.Answer;
import com.example.diasoft_course_spring.domain.Question;
import com.example.diasoft_course_spring.service.QuestionService;
import com.example.diasoft_course_spring.util.ConsoleUtil;

import java.util.List;

public class QuestionServiceImpl implements QuestionService {
    private final QuestionDao questionDao;
    private final ConsoleUtil consoleUtil;

    public QuestionServiceImpl(QuestionDao questionDao, ConsoleUtil consoleUtil) {
        this.questionDao = questionDao;
        this.consoleUtil = consoleUtil;
    }

    @Override
    public List<Question> getAllQuestions() {
        return questionDao.findAll();
    }

    @Override
    public void displayQuestion(Question question) {
        consoleUtil.printLine("\nQuestion #" + question.getId() + ": " + question.getText());
        consoleUtil.printLine("Type: " + question.getType().getDisplayName());

        if (question.hasAnswers()) {
            consoleUtil.printLine("Possible answers:");
            List<Answer> answers = question.getAnswers();
            for (int i = 0; i < answers.size(); i++) {
                char letter = (char) ('A' + i);
                consoleUtil.printLine("  " + letter + ") " + answers.get(i).getText());
            }
        }
    }

    @Override
    public void displayAllQuestions() {
        List<Question> questions = getAllQuestions();
        for (Question question : questions) {
            displayQuestion(question);
        }
    }
}