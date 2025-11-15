package com.example.Spring_boot_rest_secu.controller;

import com.example.Spring_boot_rest_secu.model.JobPost;
import com.example.Spring_boot_rest_secu.service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
public class JobRestController {

    @Autowired
    private JobService service;

    @GetMapping("jobPosts")
    public List<JobPost> getAllJobs() {
        return service.getAllJobs();
    }

    @GetMapping("/jobPost/{postId}")
    @PreAuthorize("hasRole('ADMIN')")
    public JobPost getJob(@PathVariable int postId) {
        return service.getJob(postId);
    }

    @PostMapping("jobPost")
    public JobPost addJob(@RequestBody JobPost jobPost) {
        service.addJob(jobPost);
        return service.getJob(jobPost.getPostId());
    }

    // ✅ Updated PUT mapping with PathVariable
    @PutMapping("jobPost/{postId}")
    public JobPost updateJob(@PathVariable int postId, @RequestBody JobPost jobPost) {
        jobPost.setPostId(postId); // ensure ID is correct
        service.updateJob(jobPost);
        return service.getJob(postId);
    }

    @DeleteMapping("jobPost/{postId}")
    @PreAuthorize("hasRole('ADMIN')")
    public String deleteJob(@PathVariable int postId) {
        service.deleteJob(postId);
        return "Deleted";
    }

    @GetMapping("jobPosts/keyword/{keyword}")
    public List<JobPost> searchByKeyword(@PathVariable("keyword") String keyword){
        return service.search(keyword);
    }

    @GetMapping("load")
    public String loadData() {
        service.load();
        return "success";
    }
}
