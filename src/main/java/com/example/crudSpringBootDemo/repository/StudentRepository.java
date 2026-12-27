package com.example.crudSpringBootDemo.repository;

import com.example.crudSpringBootDemo.model.Student;
import org.springframework.stereotype.Component;

@Component
public class StudentRepository {

    public Student saveStudent(Student studentRequest){
        System.out.println("Inside the repository");
        return null;
    }
}
