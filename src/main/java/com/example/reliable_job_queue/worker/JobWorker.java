package com.example.reliable_job_queue.worker;

import com.example.reliable_job_queue.executor.JobExecutor;
import com.example.reliable_job_queue.repository.JobRepository;

import java.util.List;
import java.util.Optional;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.example.reliable_job_queue.entity.Job;
import com.example.reliable_job_queue.entity.JobStatus;


@Component
public class JobWorker {
    private List<JobExecutor> jobExecutors;
    private JobRepository jobRepository;

    public JobWorker(List<JobExecutor> jobExecutors , JobRepository jobRepository){
        this.jobExecutors = jobExecutors;
        this.jobRepository = jobRepository;
    }

    private List<Job> getPendingJobs(){
        List<Job> jobs = jobRepository.findByStatus(JobStatus.PENDING);
        return jobs;
    }

    private Optional<JobExecutor> findExecutor(List<JobExecutor> list , String jobType){

        for(JobExecutor exec : list){
            if(exec.getSupportedJobType().equals(jobType)){
                return Optional.of(exec);
            }
        }
        return Optional.empty();
    }

    private void executeJob(JobExecutor executor , Job job){
        executor.execute(job);
    }

    private void statusChange(Job job , JobStatus status){
        job.setStatus(status);
    }

    private void saveJob(Job job){
        jobRepository.save(job);
    }

    @Scheduled(fixedRate = 5000)
    public void worker(){
        List<Job> availableJobs = getPendingJobs();
        for(Job job: availableJobs){
            Optional<JobExecutor> exec = findExecutor(jobExecutors, job.getJobType());
            if(exec.isEmpty()){
                continue;
            }
            statusChange(job , JobStatus.RUNNING);
            saveJob(job);
            try{
                executeJob(exec.get(), job);
                statusChange(job, JobStatus.COMPLETED);
                saveJob(job);
            }
            catch(Exception e){
                statusChange(job , JobStatus.FAILED);
                saveJob(job);
                System.out.println("Execution failed" + " : " + e);
            }
            
        }
    }
}
