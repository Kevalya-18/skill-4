package com.example.student;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Bean
    public Student student() {
        Student s = new Student();  // Needs default constructor
        s.setStudentId(201);        // Setter for studentId
        s.setName("Charlie");       // Setter for name
        s.setCourse("Spring");      // Setter for course
        s.setYear(1);               // Setter for year
        return s;
    }
}