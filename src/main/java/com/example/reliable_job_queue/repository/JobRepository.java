package com.example.reliable_job_queue.repository;

import com.example.reliable_job_queue.entity.Job;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JobRepository extends JpaRepository<Job , Long> {
    
}
