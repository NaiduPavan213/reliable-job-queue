package com.example.reliable_job_queue.service;

import com.example.reliable_job_queue.repository.JobRepository;

import org.springframework.stereotype.Service;

import com.example.reliable_job_queue.dto.RequestDTO;
import com.example.reliable_job_queue.dto.ResponseDTO;
import com.example.reliable_job_queue.entity.Job;

@Service
public class JobService {
    private JobRepository jobRepository;

    public JobService(JobRepository jobRepository){
        this.jobRepository = jobRepository;
    }

    public ResponseDTO createJob(RequestDTO request){

        Job job = new Job(
            request.getJobType() ,
            request.getPayload() , 
            request.getPriority() , 
            request.getScheduledAt()
        );

        Job savedJob = jobRepository.save(job);

        ResponseDTO response = new ResponseDTO(savedJob.getId(), savedJob.getStatus());

        return response;
    }
}
