package com.osen.batch_anime_processing.listeners;

import org.springframework.batch.core.StepExecution;
import org.springframework.batch.core.StepExecutionListener;
import org.springframework.stereotype.Component;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
public class CustomStepExecution implements StepExecutionListener{

    @Override
    public void beforeStep(StepExecution stepExecution) {
        
        
    }

}
