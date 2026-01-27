package com.example.diasoft_course_spring.util;

import java.util.Scanner;

public class ConsoleUtil {
    private final Scanner scanner;

    public ConsoleUtil() {
        this.scanner = new Scanner(System.in);
    }

    public void printLine(String text) {
        System.out.println(text);
    }

    public void print(String text) {
        System.out.print(text);
    }

    public String readLine(String prompt) {
        print(prompt);
        return scanner.nextLine().trim();
    }

    public void close() {
        if (scanner != null) {
            scanner.close();
        }
    }
}