package com.example.reliable_job_queue.executor;

import org.springframework.stereotype.Component;

import com.example.reliable_job_queue.entity.Job;

@Component
public class EmailExecutor implements JobExecutor{
    public String getSupportedJobType(){
        return "EMAIL";
    }

    public void execute(Job job){
        return;
        // throw new RuntimeException("Email execution failed");
    }
}
