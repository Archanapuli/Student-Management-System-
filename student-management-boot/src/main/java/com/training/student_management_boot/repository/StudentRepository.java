package com.training.student_management_boot.repository;

import com.training.student_management_boot.model.student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<student, Long> {

}