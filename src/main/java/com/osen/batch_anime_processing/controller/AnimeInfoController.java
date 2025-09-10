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
    private final Job job;

    @PostMapping("/import")
    public void importRawDataset() {
        
        JobParameters jobParameters = new JobParametersBuilder()
                    .addLong("startAt", System.currentTimeMillis())
                    .toJobParameters();                 

        try {
            jobLauncher.run(job, jobParameters);
        }catch(JobExecutionAlreadyRunningException 
                    | JobRestartException 
                    | JobInstanceAlreadyCompleteException 
                    | JobParametersInvalidException e) {
            e.printStackTrace();
        }

        
    }
    

}
