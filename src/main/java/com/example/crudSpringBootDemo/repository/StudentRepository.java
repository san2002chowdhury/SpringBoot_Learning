package com.example.crudSpringBootDemo.repository;

import com.example.crudSpringBootDemo.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

//@Repository
public interface StudentRepository extends JpaRepository<Student,Long> {
//
//    public Student saveStudent(Student studentRequest){
//        System.out.println("Inside the repository");
//        return null;
//    }

}
