package com.osen.batch_anime_processing.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class AnimeInfo {

    @Id
    @Column(name = "anime_id")
    private Long animeId;
    private String name;
    
    @Column(name = "english_name")
    private String englishName;
    @Column(name = "other_name")
    private String otherName;

    private String score;
    private String genres;
    private String type;
    private String episodes; 
    private String aired; 
    private String studios;
    private String source;
    private String rating;
    private Double popularity;

}
