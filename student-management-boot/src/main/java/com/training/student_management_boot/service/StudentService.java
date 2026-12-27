package com.training.student_management_boot.service;

import com.training.student_management_boot.model.student;
import com.training.student_management_boot.repository.StudentRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    // Add a student
    public student addStudent(student student) {
        return repository.save(student);
    }

    // Get all students
    public List<student> getAllStudents() {
        return repository.findAll();
    }

    // Get student by ID
    public student getStudentById(Long id) {
        return repository.findById(id).orElse(null);
    }

    // Update student
    public student updateStudent(Long id, student updatedStudent) {

        student existingStudent = repository.findById(id).orElse(null);

        if (existingStudent == null) {
            return null;
        }

        existingStudent.setFullName(updatedStudent.getFullName());
        existingStudent.setEmail(updatedStudent.getEmail());
        existingStudent.setCourse(updatedStudent.getCourse());
        existingStudent.setAge(updatedStudent.getAge());

        return repository.save(existingStudent);
    }

    // Delete student
    public boolean deleteStudent(Long id) {

        if (!repository.existsById(id)) {
            return false;
        }

        repository.deleteById(id);
        return true;
    }
}