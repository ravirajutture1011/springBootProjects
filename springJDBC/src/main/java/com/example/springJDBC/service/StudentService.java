package com.example.springJDBC.service;

import com.example.springJDBC.model.Student;
import com.example.springJDBC.repository.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {
    private StudentRepo repo;

    public StudentRepo getRepo() {
        return repo;
    }
    //injecting is important because u will get error.
    @Autowired
    public void setRepo(StudentRepo repo) {
        this.repo = repo;
    }
    public  void addStudent(Student s){
        repo.save(s);
    }

    public List<Student> getAllStudents() {
        return repo.findAll();
    }
}
