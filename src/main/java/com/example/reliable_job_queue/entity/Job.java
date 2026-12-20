package com.example.reliable_job_queue.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import java.time.Instant;

import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;

import tools.jackson.databind.JsonNode;
import org.hibernate.type.SqlTypes;
import org.hibernate.annotations.JdbcTypeCode;

@Entity
@Table(name = "jobs")
public class Job {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
        
    private String jobType;

    @JdbcTypeCode(SqlTypes.JSON)
    private JsonNode payload;

    @Enumerated(EnumType.STRING)
    private JobStatus status;

    private int priority;

    private int attemptCount;

    private int maxAttempts;

    private Instant scheduledAt;

    private Instant createdAt;

    private Instant updatedAt;

    protected Job(){}

    public Job(String jobType , JsonNode payload , int priority , Instant scheduledAt){
        this.jobType = jobType;
        this.payload = payload;
        this.priority = priority;
        this.scheduledAt = scheduledAt;
        this.status = JobStatus.PENDING;
        this.attemptCount = 0;
        this.maxAttempts = 3;
        this.createdAt = Instant.now();
        this.updatedAt = this.createdAt;
    }

    public long getId() {
        return id;
    }

    public String getJobType() {
        return jobType;
    }

    public JsonNode getPayload() {
        return payload;
    }

    public JobStatus getStatus() {
        return status;
    }

    public int getPriority() {
        return priority;
    }

    public int getAttemptCount() {
        return attemptCount;
    }

    public int getMaxAttempts() {
        return maxAttempts;
    }

    public Instant getScheduledAt() {
        return scheduledAt;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    public void setStatus(JobStatus status){
        this.status = status;
    }
}