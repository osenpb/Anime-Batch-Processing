package com.osen.batch_anime_processing.controller;

import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;

import org.springframework.batch.core.Job;

import org.springframework.batch.core.JobParameters;
import org.springframework.batch.core.JobParametersBuilder;
import org.springframework.batch.core.JobParametersInvalidException;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.batch.core.repository.JobExecutionAlreadyRunningException;
import org.springframework.batch.core.repository.JobInstanceAlreadyCompleteException;
import org.springframework.batch.core.repository.JobRestartException;
import org.springframework.web.bind.annotation.PostMapping;





@RestController
@RequiredArgsConstructor
public class AnimeInfoController {
    
    private final JobLauncher jobLauncher;
    private final Job job1; // esta inyectando el runJob
    private final Job job2;
    
    @PostMapping("/import")
    public String importRawDataset() {
        return runJob(job1);
        
    }
    
    @PostMapping("/anime-summary")
    public String animeSummary() {
        return runJob(job2);
        
    }
    
    private String runJob(Job job) {
        JobParameters jobParameters = new JobParametersBuilder()
                .addLong("startAt", System.currentTimeMillis()) // evita conflictos con ejecuciones anteriores
                .toJobParameters();

        try {
            jobLauncher.run(job, jobParameters);
            return job.getName() + " lanzado correctamente 🚀";
        } catch (JobExecutionAlreadyRunningException 
                | JobRestartException 
                | JobInstanceAlreadyCompleteException 
                | JobParametersInvalidException e) {
            e.printStackTrace();
            return "Error al ejecutar " + job.getName() + ": " + e.getMessage();
        }
    }

}
