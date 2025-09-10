package com.osen.batch_anime_processing.config;

import javax.sql.DataSource;

import org.springframework.batch.item.database.JdbcCursorItemReader;
import org.springframework.batch.item.database.builder.JdbcCursorItemReaderBuilder;
import org.springframework.batch.item.file.FlatFileItemReader;
import org.springframework.batch.item.file.LineMapper;
import org.springframework.batch.item.file.mapping.BeanWrapperFieldSetMapper;
import org.springframework.batch.item.file.mapping.DefaultLineMapper;
import org.springframework.batch.item.file.transform.DelimitedLineTokenizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.FileSystemResource;
import org.springframework.jdbc.core.BeanPropertyRowMapper;

import com.osen.batch_anime_processing.model.AnimeInfo;


@Configuration
public class ReaderConfig {

    String fileLocation = "src/main/resources/anime-dataset-2023_shorted.csv";

    @Bean
    public FlatFileItemReader<AnimeInfo> itemReader() {
        FlatFileItemReader<AnimeInfo> itemReader = new FlatFileItemReader<>();
        itemReader.setResource(new FileSystemResource(fileLocation));
        itemReader.setName("csvReader");
        itemReader.setLinesToSkip(1);
        itemReader.setLineMapper(lineMapper());

        return itemReader;
    }

    private LineMapper<AnimeInfo> lineMapper() {
        DefaultLineMapper<AnimeInfo> lineMapper = new DefaultLineMapper<>();

        DelimitedLineTokenizer lineTokenizer = new DelimitedLineTokenizer();
        lineTokenizer.setDelimiter(",");
        lineTokenizer.setStrict(false);
        lineTokenizer.setNames("anime_id", "name", "english_name", "other_name","score", "genres", "type", "episodes", "aired", "studios", "source", "rating", "popularity");
        
        BeanWrapperFieldSetMapper<AnimeInfo> fieldSetMapper = new BeanWrapperFieldSetMapper<>();
        fieldSetMapper.setTargetType(AnimeInfo.class);

        lineMapper.setLineTokenizer(lineTokenizer);
        lineMapper.setFieldSetMapper(fieldSetMapper);
    
        return lineMapper;

    }

    
    // Se lee la info de AnimeInfo
    @Bean
    public JdbcCursorItemReader<AnimeInfo> readerFromDbAnimeInfoToDbAnimeSummary(DataSource dataSource) {
    return new JdbcCursorItemReaderBuilder<AnimeInfo>()
            .name("readerFromDbA")
            .dataSource(dataSource)
            .sql("SELECT anime_id, name, english_name, other_name, genres FROM anime_info WHERE genres LIKE '%Sci%'") // criterio
            .rowMapper(new BeanPropertyRowMapper<>(AnimeInfo.class))
            .build();
    }

}
