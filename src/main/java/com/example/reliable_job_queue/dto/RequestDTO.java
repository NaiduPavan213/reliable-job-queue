package com.example.reliable_job_queue.dto;

import java.time.Instant;
import tools.jackson.databind.JsonNode;

public class RequestDTO {
    
    private String jobType;

    private JsonNode payload;

    private int priority;

    private Instant scheduledAt;

    public String getJobType(){
        return jobType;
    }

    public JsonNode getPayload(){
        return payload;
    }

    public int getPriority(){
        return priority;
    }

    public Instant getScheduledAt(){
        return scheduledAt;
    }


    public void setJobType(String jobType){
        this.jobType = jobType;
    }

    public void setPayload(JsonNode payload){
        this.payload = payload;
    }

    public void setPriority(int priority){
        this.priority = priority;
    }

    public void setScheduledAt(Instant scheduledAt){
        this.scheduledAt = scheduledAt;
    }
}
