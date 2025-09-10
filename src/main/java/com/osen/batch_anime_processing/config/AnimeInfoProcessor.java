package com.osen.batch_anime_processing.config;

import org.springframework.batch.item.ItemProcessor;
import org.springframework.stereotype.Component;

import com.osen.batch_anime_processing.model.AnimeInfo;

@Component
public class AnimeInfoProcessor implements ItemProcessor<AnimeInfo, AnimeInfo> {

        @Override
        public AnimeInfo process(AnimeInfo animeInfo) throws Exception {
            
            return animeInfo;
        }
        
    }