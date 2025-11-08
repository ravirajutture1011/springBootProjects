package com.example.SpringBootREST.service;

import com.example.SpringBootREST.model.JobPost;
import com.example.SpringBootREST.repo.JobRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class JobService {

    @Autowired
    public JobRepo repo;

    public List<JobPost> getAllJobs(){
        return repo.getAllJobs();
    }

    public void addJobPost(JobPost post){
        repo.addJobPost(post);
    }

    public JobPost getPost(int postId) {
        return repo.getPost(postId);
    }

    public JobPost updateJob(JobPost job) {
        return repo.updateJob(job);
    }

    public String deletePost(int postId) {
        return  repo.deletePost(postId);
    }
}
