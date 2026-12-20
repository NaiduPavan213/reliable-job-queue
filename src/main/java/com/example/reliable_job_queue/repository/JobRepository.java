package com.example.reliable_job_queue.repository;

import com.example.reliable_job_queue.entity.Job;
import com.example.reliable_job_queue.entity.JobStatus;


import java.util.List;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JobRepository extends JpaRepository<Job , Long> {
    public List<Job> findByStatus(JobStatus status);
}
