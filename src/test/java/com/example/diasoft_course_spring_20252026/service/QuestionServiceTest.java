package com.example.diasoft_course_spring_20252026.service;

import com.example.diasoft_course_spring.dao.QuestionDao;
import com.example.diasoft_course_spring.domain.Question;
import com.example.diasoft_course_spring.domain.Answer;
import com.example.diasoft_course_spring.domain.QuestionType;
import com.example.diasoft_course_spring.service.QuestionService;
import com.example.diasoft_course_spring.service.impl.QuestionServiceImpl;
import com.example.diasoft_course_spring.util.ConsoleUtil;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class QuestionServiceTest {

    @Mock
    private QuestionDao questionDao;

    @Mock
    private ConsoleUtil consoleUtil;

    private QuestionService questionService;

    @BeforeEach
    void setUp() {
        questionService = new QuestionServiceImpl(questionDao, consoleUtil);
    }

    @Test
    void testGetAllQuestions() {
        // Given
        Question question = new Question(1, "Test question?", QuestionType.SINGLE_CHOICE,
                Arrays.asList(new Answer("Answer 1", true)));

        when(questionDao.findAll()).thenReturn(Arrays.asList(question));

        // When
        List<Question> result = questionService.getAllQuestions();

        // Then
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("Test question?", result.get(0).getText());

        verify(questionDao, times(1)).findAll();
    }

    @Test
    void testDisplayAllQuestions() {
        // Given
        Question question = new Question(1, "Test question?", QuestionType.SINGLE_CHOICE,
                Arrays.asList(new Answer("Answer 1", true)));

        when(questionDao.findAll()).thenReturn(Arrays.asList(question));

        // When
        questionService.displayAllQuestions();

        // Then
        verify(questionDao, times(1)).findAll();
        verify(consoleUtil, atLeastOnce()).printLine(anyString());
    }
}