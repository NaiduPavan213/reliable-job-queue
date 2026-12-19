package com.example.reliable_job_queue.dto;

import com.example.reliable_job_queue.entity.JobStatus;


public class ResponseDTO {
    
    private long id;

    private JobStatus status; 

    public ResponseDTO(long id , JobStatus status){
        this.id = id;
        this.status = status;
    }

    public long getId(){
        return id;
    }

    public JobStatus getStatus(){
        return status;
    } 
}
