package com.osen.batch_anime_processing.config;

import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;

import org.springframework.batch.item.data.RepositoryItemWriter;
import org.springframework.batch.item.database.JdbcBatchItemWriter;
import org.springframework.batch.item.database.JdbcCursorItemReader;
import org.springframework.batch.item.file.FlatFileItemReader;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.task.SimpleAsyncTaskExecutor;
import org.springframework.core.task.TaskExecutor;
import org.springframework.transaction.PlatformTransactionManager;

import com.osen.batch_anime_processing.model.AnimeInfo;

import lombok.RequiredArgsConstructor;

@Configuration
@RequiredArgsConstructor
public class BatchJobConfig {

    private final FlatFileItemReader<AnimeInfo> itemReader;
    private final RepositoryItemWriter<AnimeInfo> writer;
    private final AnimeInfoProcessor processor;
    private final JobRepository jobRepository;
    private final PlatformTransactionManager platformTransactionManager;
    private final JdbcBatchItemWriter<AnimeInfo> writerToAnimeSummary;
    private final JdbcCursorItemReader<AnimeInfo> readerFromDbAnimeInfoToDbAnimeSummary;


    //CSV TO BD
    public Step step1() {
        return new StepBuilder("csvImport", jobRepository)
                    .<AnimeInfo, AnimeInfo>chunk(10, platformTransactionManager)
                    .reader(itemReader)
                    .processor(processor) 
                    .writer(writer)
                    .taskExecutor(taskExecutor())
                    .build();
    }


    //ANIMEINFO TO ANIMESUMMARY
    public Step step2() {
         return new StepBuilder("FromTableAToTableB", jobRepository)
                                .<AnimeInfo, AnimeInfo>chunk(100, platformTransactionManager)
                                .reader(readerFromDbAnimeInfoToDbAnimeSummary)
                                .writer(writerToAnimeSummary)
                                .build();
    }

    @Bean 
    TaskExecutor taskExecutor() {
        SimpleAsyncTaskExecutor asyncTaskExecutor = new SimpleAsyncTaskExecutor();
        asyncTaskExecutor.setConcurrencyLimit(10); 
        return asyncTaskExecutor;
        // gestiona con asincronia la cantidad que se quiere leer a la vez, esto mejora la performance. 
        // Depende de los recursos disponibles.
        // NOTA: Si lo que buscas es numerar el ID de manera consecutiva, no uses esto, la concurrencia hará que se enumeren en desorden.
    }


    @Bean
    public Job runJob() {
        return new JobBuilder("importsAnimeInfo", jobRepository)
                    .start(step1())
                    .next(step2())
                    .build();
    }



}
