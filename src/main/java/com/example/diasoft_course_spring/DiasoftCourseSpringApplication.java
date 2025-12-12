package com.example.diasoft_course_spring;

import com.example.diasoft_course_spring.service.TestService;
//import org.springframework.boot.SpringApplication;
//import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.support.ClassPathXmlApplicationContext;

//@SpringBootApplication
public class DiasoftCourseSpringApplication {

    public static void main(String[] args) {
        ClassPathXmlApplicationContext context =
                new ClassPathXmlApplicationContext("classpath:application-context.xml");

        TestService testService = context.getBean("testService", TestService.class);
        testService.startTest();

        context.close();
    }

}
