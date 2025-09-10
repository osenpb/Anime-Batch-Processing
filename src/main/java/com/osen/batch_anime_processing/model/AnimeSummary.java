package com.osen.batch_anime_processing.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "anime_summary")
public class AnimeSummary {
    
    @Id
    @Column(name = "anime_id")
    private Long animeId;
    private String name;
    @Column(name = "english_name")
    private String englishName;
    @Column(name = "other_name")
    private String otherName;
    private String genres;
}
