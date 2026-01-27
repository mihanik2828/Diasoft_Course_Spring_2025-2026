package com.example.diasoft_course_spring.service.impl;


import com.example.diasoft_course_spring.domain.Student;
import com.example.diasoft_course_spring.service.QuestionService;
import com.example.diasoft_course_spring.service.TestService;
import com.example.diasoft_course_spring.util.ConsoleUtil;

public class ConsoleTestServiceImpl implements TestService {
    private final QuestionService questionService;
    private final ConsoleUtil consoleUtil;

    public ConsoleTestServiceImpl(QuestionService questionService, ConsoleUtil consoleUtil) {
        this.questionService = questionService;
        this.consoleUtil = consoleUtil;
    }

    @Override
    public void startTest() {
        consoleUtil.printLine("Welcome to Student Testing System!");

        // Получаем данные студента
        String lastName = consoleUtil.readLine("Enter your last name: ");
        String firstName = consoleUtil.readLine("Enter your first name: ");

        Student student = new Student(firstName, lastName);
        consoleUtil.printLine("Student: " + student.toString());

        // Выводим все вопросы
        displayAllQuestions();
    }

    @Override
    public void displayAllQuestions() {
        consoleUtil.printLine("\n=== Test Questions ===");
        questionService.displayAllQuestions();
        consoleUtil.printLine("=== End of Questions ===");
    }
}