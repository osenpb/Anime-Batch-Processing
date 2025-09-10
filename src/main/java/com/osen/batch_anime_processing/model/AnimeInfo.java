package com.osen.batch_anime_processing.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class AnimeInfo {

    @Id
    private Long anime_id;
    private String Name;
    private String English_name;
    private String Other_name;
    private String Score;
    private String Genres;
    private String Type;
    private String Episodes; 
    private String Aired; 
    private String Studios;
    private String Source;
    private String Rating;
    private Double Popularity;

}
