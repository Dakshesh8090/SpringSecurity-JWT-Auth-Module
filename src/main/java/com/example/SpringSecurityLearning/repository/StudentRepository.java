package com.example.SpringSecurityLearning.repository;

import com.example.SpringSecurityLearning.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {
    Student findStudentById(Long id);
}
