package com.student.repository;

import java.util.ArrayList;
import java.util.List;
import com.student.model.Student;

public class InMemoryStudentRepository
        implements StudentRepository {

    private final List<Student> students =
            new ArrayList<>();

    private int nextId = 1;

    @Override
    public void save(Student student) {
        student.setId(nextId++);
        students.add(student);
    }

    @Override
    public List<Student> findAll() {
        return new ArrayList<>(students);
    }

    @Override
    public Student findById(int id) {

        for (Student student : students) {
            if (student.getId() == id) {
                return student;
            }
        }

        return null;
    }

    @Override
    public boolean update(Student student) {

        for (int i = 0; i < students.size(); i++) {

            if (students.get(i).getId()
                    == student.getId()) {

                students.set(i, student);
                return true;
            }
        }

        return false;
    }

    @Override
    public boolean deleteById(int id) {

        return students.removeIf(
            student -> student.getId() == id
        );
    }
}