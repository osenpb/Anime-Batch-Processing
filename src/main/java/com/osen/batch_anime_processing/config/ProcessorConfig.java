package com.osen.batch_anime_processing.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


@Configuration
public class ProcessorConfig {
   
    @Bean
    public AnimeInfoProcessor processor() {
        return new AnimeInfoProcessor();
    }


}
