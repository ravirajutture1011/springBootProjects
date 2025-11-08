package com.example.springDataJPA.repo;

import com.example.springDataJPA.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface StudentRepo extends JpaRepository<Student,Integer> {
    List<Student> findByName(String name);
    List<Student> findByAgeGreaterThan(int age);
}
