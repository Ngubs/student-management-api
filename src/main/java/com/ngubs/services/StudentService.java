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

    public Student getStudentById(Integer id){
        return studentRepo.findById(id).orElseThrow(
                () -> new IllegalStateException("Student with id " + id + " not found!")
        );
    }

    public void addNewStudent(Student student){
        studentRepo.save(student);
    }

    public void deleteStudentById(Integer id){
        studentRepo.deleteById(id);
    }

    public void updateStudentById(Integer id, Student student){
        Student studentToUpdate =  studentRepo.findById(id).orElseThrow(
                    () -> new  IllegalStateException("Student with id " + id + " not found!"));

        studentToUpdate.setFirstName(student.getFirstName());
        studentToUpdate.setLastName(student.getLastName());
        studentToUpdate.setEmail(student.getEmail());
        studentToUpdate.setCellNumber(student.getCellNumber());

       studentRepo.save(studentToUpdate);
    }


}
