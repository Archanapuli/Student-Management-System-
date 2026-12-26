package com.student.service;

import com.student.model.Student;
import com.student.repository.StudentRepository;

public class StudentService {

    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    private boolean validate(Student student) {

        if (student.getFullName() == null ||
            student.getFullName().trim().length() < 2) {

            System.out.println("Invalid student name");
            return false;
        }

        if (student.getEmail() == null ||
            !student.getEmail().matches(
                "^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")) {

            System.out.println("Invalid email");
            return false;
        }

        if (student.getCourse() == null ||
            student.getCourse().trim().isEmpty()) {

            System.out.println("Course is required");
            return false;
        }

        if (student.getAge() < 16 ||
            student.getAge() > 100) {

            System.out.println(
                "Age must be between 16 and 100"
            );
            return false;
        }

        return true;
    }

    public void registerStudent(Student student) {

        if (validate(student)) {
            repository.save(student);
            System.out.println(
                "Student added successfully"
            );
        }
    }

    public void displayStudents() {

        if (repository.findAll().isEmpty()) {
            System.out.println("No students found");
            return;
        }

        for (Student student : repository.findAll()) {
            System.out.println(student);
        }
    }

    public void searchStudent(int id) {

        Student student = repository.findById(id);

        if (student != null) {
            System.out.println(student);
        } else {
            System.out.println("Student not found");
        }
    }

    public void updateStudent(Student student) {

        if (!validate(student)) {
            return;
        }

        if (repository.update(student)) {
            System.out.println(
                "Student updated successfully"
            );
        } else {
            System.out.println("Student not found");
        }
    }

    public void deleteStudent(int id) {

        if (repository.deleteById(id)) {
            System.out.println(
                "Student deleted successfully"
            );
        } else {
            System.out.println("Student not found");
        }
    }
}