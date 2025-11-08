package com.example.SpringBootRESTUsingJPA.controller;

import com.example.SpringBootRESTUsingJPA.model.JobPost;
import com.example.SpringBootRESTUsingJPA.service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
public class JobRestController {
    @Autowired
    private JobService service;

    @GetMapping("jobPosts")
    public List<JobPost> getAllJobs(){
        return service.getAllJobs();
    }
    @PostMapping("job")
    public ResponseEntity<JobPost> postJob( @RequestBody JobPost job){
        service.addJobPost(job);
        return new ResponseEntity<>(job, HttpStatus.CREATED);
    }
    @GetMapping("getPost/{postId}")
    public JobPost getPost(@PathVariable("postId") int postId){
        return service.getPost(postId);
    }
    @PutMapping("jobPost")
    public JobPost updateJob(@RequestBody JobPost job){
        return service.updateJob(job);
    }
    @DeleteMapping("jobPost/{postId}")
    public String deletePost(@PathVariable("postId") int postId){
        return service.deletePost(postId);
    }

    @GetMapping("load")
    public String loadData(){
       return service.loadData();
    }
    @GetMapping("jobPosts/search/{keyword}")
    public List<JobPost>search(@PathVariable("keyword") String keyword){
        return service.search(keyword);
    }
}
