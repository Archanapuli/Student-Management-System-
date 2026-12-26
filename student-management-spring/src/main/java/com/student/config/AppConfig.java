package com.student.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.student.repository.InMemoryStudentRepository;
import com.student.repository.StudentRepository;
import com.student.service.StudentService;

@Configuration
public class AppConfig {

    @Bean
    public StudentRepository studentRepository() {
        return new InMemoryStudentRepository();
    }

    @Bean
    public StudentService studentService(
            StudentRepository repository) {

        return new StudentService(repository);
    }
}