package com.osen.batch_anime_processing.config;

import org.springframework.batch.item.ItemProcessor;
import org.springframework.stereotype.Component;

import com.osen.batch_anime_processing.model.AnimeInfo;
import com.osen.batch_anime_processing.model.AnimeSummary;


@Component
public class AnimeInfoToSummaryProcessor implements ItemProcessor<AnimeInfo, AnimeSummary> {

    @Override
    public AnimeSummary process(AnimeInfo animeInfo) throws Exception {
        
        AnimeSummary animeSummary = new AnimeSummary();

        animeSummary.setAnimeId(animeInfo.getAnimeId());
        animeSummary.setName(animeInfo.getName());
        animeSummary.setEnglishName(animeInfo.getEnglishName());
        animeSummary.setOtherName(animeInfo.getOtherName());
        animeSummary.setGenres(animeInfo.getGenres());
        return animeSummary;
    }
    
}
