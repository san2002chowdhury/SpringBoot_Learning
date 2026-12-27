package com.example.crudSpringBootDemo.service;

import com.example.crudSpringBootDemo.model.Student;
import com.example.crudSpringBootDemo.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {
    @Autowired
    private StudentRepository studentRepository;

    public Student createStudent(Student studentRequest) {
//        System.out.println("Inside the service");
        studentRequest.setDeleted(false);
        Student studentResponse = studentRepository.save(studentRequest);
        return studentResponse;
    }

    public Student getStudent(Long id) {
        Optional<Student> studentResponse =  studentRepository.findByIdAndDeletedIsFalse(id);
        if(studentResponse.isPresent()){
            return studentResponse.get();
        }
        return null;
    }

    public List<Student> getAllStudents() {
        List<Student> studentsList = studentRepository.findByDeletedIsFalse();
        return studentsList;
    }

    public Student updateStudent(Long id, Student studentRequest) {
        Optional<Student> studentResponse = studentRepository.findByIdAndDeletedIsFalse(id);
        if(studentResponse.isEmpty()){
            return null;
        }
        Student updatedStudent = studentResponse.get();
        updatedStudent.setName(studentRequest.getName());
        updatedStudent.setRollNo(studentRequest.getRollNo());
        updatedStudent.setEmail(studentRequest.getEmail());
        updatedStudent.setSubject(studentRequest.getSubject());
        updatedStudent.setAge(studentRequest.getAge());
        updatedStudent.setDeleted(false);
        return  studentRepository.save(updatedStudent);
    }

    public Boolean deleteStudent(Long id) {
       Boolean isPresent =  studentRepository.existsById(id);
       if(!isPresent){
           return false;
       }

       studentRepository.deleteById(id);
       return true;
    }

    public Boolean deleteStudentSoft(Long id) {
        Optional<Student> existingStudent = studentRepository.findByIdAndDeletedIsFalse(id);

        if(existingStudent.isEmpty()) return false;

        Student studentToSave = existingStudent.get();
        studentToSave.setDeleted(true);
        studentRepository.save(studentToSave);
        return true;
    }
}
