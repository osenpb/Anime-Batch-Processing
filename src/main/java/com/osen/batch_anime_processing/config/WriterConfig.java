package com.osen.batch_anime_processing.config;

import javax.sql.DataSource;

import org.springframework.batch.item.data.RepositoryItemWriter;
import org.springframework.batch.item.database.JdbcBatchItemWriter;
import org.springframework.batch.item.database.builder.JdbcBatchItemWriterBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.osen.batch_anime_processing.model.AnimeInfo;
import com.osen.batch_anime_processing.model.AnimeSummary;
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
    public JdbcBatchItemWriter<AnimeSummary> writerToAnimeSummary(DataSource dataSource) {
        return new JdbcBatchItemWriterBuilder<AnimeSummary>()
            .dataSource(dataSource) //toma la info del properties
            .sql("INSERT INTO anime_summary (anime_id, name, english_name, other_name, genres) VALUES (:animeId, :name, :englishName, :otherName, :genres)")
            .beanMapped()
            .build();
    }

}
