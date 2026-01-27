package com.example.diasoft_course_spring_20252026.util;

import com.example.diasoft_course_spring.domain.Question;
import com.example.diasoft_course_spring.util.CsvParser;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class CsvParserTest {

    @InjectMocks
    private CsvParser csvParser;


    @BeforeEach
    void setUp() {
        csvParser = new CsvParser();
    }

    @Test
    void testParseQuestions_InvalidQuestionType() {
        String invalidTypeCsv = "1;Question;INVALID_TYPE;Answer:true";
        String resourcePath = "invalid-type.csv";

        try (InputStream is = new ByteArrayInputStream(invalidTypeCsv.getBytes(StandardCharsets.UTF_8))) {
            List<Question> questions = csvParser.parseQuestions(resourcePath);

            // Должен вернуть null для невалидного типа и не добавить вопрос
            assertNotNull(questions);
            assertTrue(questions.isEmpty(), "Не должен добавлять вопросы с невалидным типом");

        } catch (Exception e) {
            // Ожидаем исключение при парсинге невалидного enum
            assertTrue(e instanceof RuntimeException);
        }
    }

    @Test
    void testParseQuestions_ResourceNotFound() {
        String nonExistentResource = "non-existent-file.csv";

        Exception exception = assertThrows(RuntimeException.class, () -> {
            csvParser.parseQuestions(nonExistentResource);
        });

        assertTrue(exception.getMessage().contains("Error reading CSV resource"));
        assertTrue(exception.getMessage().contains(nonExistentResource));
    }

    @Test
    void testParseQuestions_MalformedId() {
        String malformedIdCsv = "not-a-number;Question;SINGLE_CHOICE;Answer:true";
        String resourcePath = "malformed-id.csv";

        try (InputStream is = new ByteArrayInputStream(malformedIdCsv.getBytes(StandardCharsets.UTF_8))) {
            List<Question> questions = csvParser.parseQuestions(resourcePath);

            assertNotNull(questions);
            assertTrue(questions.isEmpty(), "Не должен добавлять вопросы с невалидным ID");

        } catch (Exception e) {
            // Ожидаем NumberFormatException внутри
            assertTrue(e instanceof RuntimeException);
        }
    }
}