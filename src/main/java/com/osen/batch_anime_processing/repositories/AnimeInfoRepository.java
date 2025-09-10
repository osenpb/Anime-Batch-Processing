package com.osen.batch_anime_processing.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.osen.batch_anime_processing.model.AnimeInfo;

public interface AnimeInfoRepository extends JpaRepository<AnimeInfo, Long>{

}
