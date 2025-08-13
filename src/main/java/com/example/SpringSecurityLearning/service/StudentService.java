package com.example.SpringSecurityLearning.service;

import com.example.SpringSecurityLearning.entity.Student;
import com.example.SpringSecurityLearning.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentService {

    private final StudentRepository studentRepository;

    public Student getStudentById(Long id) {

        if(!studentRepository.existsById(id)){
            throw new IllegalArgumentException("student not exist by:" + id);
        }

        Student student = studentRepository.findStudentById(id);

        return student;
    }

    public List<Student> getAllStudent() {
        List<Student> student = studentRepository.findAll();
        return student;
    }
}
