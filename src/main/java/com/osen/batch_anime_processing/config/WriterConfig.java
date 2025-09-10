package com.osen.batch_anime_processing.config;

import javax.sql.DataSource;

import org.springframework.batch.item.data.RepositoryItemWriter;
import org.springframework.batch.item.database.JdbcBatchItemWriter;
import org.springframework.batch.item.database.builder.JdbcBatchItemWriterBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.osen.batch_anime_processing.model.AnimeInfo;
import com.osen.batch_anime_processing.repositories.AnimeInfoRepository;

import lombok.RequiredArgsConstructor;

@Configuration
@RequiredArgsConstructor
public class WriterConfig {

    private final AnimeInfoRepository animeInfoRepository;

    @Bean
    public RepositoryItemWriter<AnimeInfo> writer() {
        RepositoryItemWriter<AnimeInfo> writer = new RepositoryItemWriter<>();
        writer.setRepository(animeInfoRepository);
        writer.setMethodName("save");

        return writer;
    }

    @Bean
    public JdbcBatchItemWriter<AnimeInfo> writerToAnimeSummary(DataSource dataSource) {
        return new JdbcBatchItemWriterBuilder<AnimeInfo>()
            .dataSource(dataSource)
            .sql("INSERT INTO anime_summary (anime_id, Name, English_name, Other_name) VALUES (:anime_id, :Name, :English_name, :Other_name)")
            .beanMapped()
            .build();
    }

}
