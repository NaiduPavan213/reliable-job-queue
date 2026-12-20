package com.example.reliable_job_queue.executor;

import com.example.reliable_job_queue.entity.Job;

public interface JobExecutor {
    public void execute(Job job);
    public String getSupportedJobType();
}
