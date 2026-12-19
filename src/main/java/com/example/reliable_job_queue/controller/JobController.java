package com.example.reliable_job_queue.controller;

import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.reliable_job_queue.service.JobService;
import com.example.reliable_job_queue.dto.RequestDTO;
import com.example.reliable_job_queue.dto.ResponseDTO;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;


@RestController
public class JobController {
    private JobService jobService;

    public JobController(JobService jobService){
        this.jobService = jobService;
    }

    @PostMapping("/api/jobs")
    public ResponseEntity<ResponseDTO> create(@RequestBody RequestDTO request){
        ResponseDTO response = jobService.createJob(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
