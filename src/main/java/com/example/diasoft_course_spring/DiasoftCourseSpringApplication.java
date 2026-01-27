package com.example.diasoft_course_spring;

import com.example.diasoft_course_spring.service.TestService;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class DiasoftCourseSpringApplication {

    public static void main(String[] args) {
        ClassPathXmlApplicationContext context =
                new ClassPathXmlApplicationContext("classpath:application-context.xml");

        TestService testService = context.getBean("testService", TestService.class);
        testService.startTest();

        context.close();
    }

}
