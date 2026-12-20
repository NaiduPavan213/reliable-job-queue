package com.example.reliable_job_queue;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class ReliableJobQueueApplication {

	public static void main(String[] args) {
		SpringApplication.run(ReliableJobQueueApplication.class, args);
	}

}
