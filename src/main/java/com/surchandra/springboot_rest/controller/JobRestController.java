package com.surchandra.springboot_rest.controller;


import com.surchandra.springboot_rest.model.JobPost;
import com.surchandra.springboot_rest.service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:3000/")
public class JobRestController {

    @Autowired
    private JobService service;

    @GetMapping(path="jobPosts", produces = {"application/json"})
  //  @ResponseBody
    public List<JobPost> getAllJobs(){
        return service.getAllJobs();
    }

    @GetMapping("jobPost/{postId}")
    public JobPost getJob(@PathVariable("postId") int postId){
        return service.getJob(postId);

    }


    @GetMapping("jobPosts/keyword/{keyword}")
    public List<JobPost> searchByKeyword(@PathVariable("keyword") String keyword){

        return service.search(keyword);
    }



    //@PostMapping(path="jobposts", consumes = {"application/json"})
    @PostMapping("jobPost")
    public JobPost addJob(@RequestBody JobPost jobPost){
        service.addJob(jobPost);
        System.out.println("Added Successfully");
        return service.getJob(jobPost.getPostId());

    }


    @PutMapping("jobPostu")
    public JobPost updateJob(@RequestBody JobPost jobPost){
        service.updateJob(jobPost);
        return service.getJob(jobPost.getPostId());
    }

    @DeleteMapping("jobPost/{postId}")
    public String deletejob(@PathVariable int postId){
        service.deletejob(postId);
        return "deleted";

    }


    @GetMapping("load")
    public String loadData(){
        service.load();
        return "data load";
    }




}
