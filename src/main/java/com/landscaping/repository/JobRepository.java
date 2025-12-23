package com.landscaping.repository;

import com.amazonaws.services.dynamodbv2.datamodeling.DynamoDBMapper;
import com.amazonaws.services.dynamodbv2.datamodeling.DynamoDBScanExpression;
import com.amazonaws.services.dynamodbv2.datamodeling.PaginatedScanList;
import com.landscaping.model.Job;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class JobRepository {
    @Autowired
    private DynamoDBMapper mapper;

    public void saveJob(final Job job) {
        mapper.save(job);
    }

    public Job getJobByJobId(final String jobId) {
        final Job job = mapper.load(Job.class, jobId);
        return  job;
    }

    public void updateJob(final Job job) {
        saveJob(job);
    }

    public void deleteJobByJobId(final String jobId) {
        Job job = new Job();
        job.setJobId(jobId);
        mapper.delete(job);
    }

    public List<Job> getAllJobs() {
        List<Job> jobs = mapper.scan(Job.class, new DynamoDBScanExpression());
        return jobs;
    }
    public PaginatedScanList<Job> getAllJobsPaginated() {
        PaginatedScanList<Job> jobs = mapper.scan(Job.class, new DynamoDBScanExpression());
        return jobs;
    }
}
