package com.student;

import org.springframework.context.annotation
        .AnnotationConfigApplicationContext;

import com.student.config.AppConfig;
import com.student.model.Student;
import com.student.service.StudentService;

public class Main {

    public static void main(String[] args) {

        AnnotationConfigApplicationContext context =
            new AnnotationConfigApplicationContext(
                AppConfig.class
            );

        StudentService service =
            context.getBean(StudentService.class);

        System.out.println("\n--- Add Students ---");

        service.registerStudent(
            new Student(0, "Rahul Sharma",
                "rahul@example.com", "Java", 22)
        );

        service.registerStudent(
            new Student(0, "Priya Reddy",
                "priya@example.com", "Python", 21)
        );

        service.registerStudent(
            new Student(0, "Kiran Kumar",
                "kiran@example.com", "Angular", 23)
        );

        System.out.println("\n--- All Students ---");
        service.displayStudents();

        System.out.println("\n--- Search Student ---");
        service.searchStudent(2);

        System.out.println("\n--- Search Missing ID ---");
        service.searchStudent(10);

        System.out.println("\n--- Update Student ---");

        service.updateStudent(
            new Student(1, "Rahul Sharma",
                "rahul@example.com", "Spring", 22)
        );

        System.out.println("\n--- Delete Student ---");
        service.deleteStudent(3);

        System.out.println("\n--- Invalid Input ---");

        service.registerStudent(
            new Student(0, "A",
                "invalid-email", "Java", 12)
        );

        System.out.println("\n--- Final Students ---");
        service.displayStudents();

        context.close();
    }
}