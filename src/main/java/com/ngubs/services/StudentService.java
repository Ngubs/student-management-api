package com.ngubs.services;

import com.ngubs.models.Student;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private final IStudentRepository studentRepo;


    public StudentService(IStudentRepository studentRepo) {
        this.studentRepo = studentRepo;
    }

    public List<Student> getAllStudents(){
        return studentRepo.findAll();
    }
}
