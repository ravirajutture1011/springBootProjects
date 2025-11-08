package com.example.SpringBootRESTUsingJPA.repo;
import com.example.SpringBootRESTUsingJPA.model.JobPost;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;


public interface JobRepo extends JpaRepository<JobPost,Integer> {
    List<JobPost> findByPostProfileContainingOrPostDescContaining(String postProfile , String postDesc);
}
