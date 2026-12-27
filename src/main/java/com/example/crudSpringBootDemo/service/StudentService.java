package com.example.crudSpringBootDemo.service;

import com.example.crudSpringBootDemo.model.Student;
import com.example.crudSpringBootDemo.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

@Component
public class StudentService {
    @Autowired
    private StudentRepository studentRepository;

    public Student createStudent(Student studentRequest) {
        System.out.println("Inside the service");
        Student studentResponse = studentRepository.saveStudent(studentRequest);
        return studentResponse;
    }
}
