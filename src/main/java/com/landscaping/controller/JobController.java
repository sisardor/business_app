package com.landscaping.controller;

import com.landscaping.model.Job;
import com.landscaping.repository.JobRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/api/v1")
public class JobController {
    @Autowired
    private JobRepository jobRepository;

    @GetMapping(value = "/jobs")
    public List<Job> getAllJobs() {
        return jobRepository.getAllJobs();
    }

    @GetMapping(value = "/jobs/{jobId}")
    public Job getJobById(@PathVariable("jobId") String jobId) {
        return jobRepository.getJobByJobId(jobId);
    }

    @PostMapping(value = "/jobs")
    public void saveJob(@RequestBody Job job) {
        jobRepository.saveJob(job);
    }

    @PutMapping(value = "/jobs")
    public void updateJob(@RequestBody Job job) {
        jobRepository.updateJob(job);
    }

    @DeleteMapping(value = "/jobs/{jobId}")
    public void deleteJob(@PathVariable("jobId") String jobId) {
        jobRepository.deleteJobByJobId(jobId);
    }
}
