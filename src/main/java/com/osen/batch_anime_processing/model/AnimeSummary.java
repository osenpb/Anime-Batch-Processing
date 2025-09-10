package com.osen.batch_anime_processing.model;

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
    private Long anime_id;
    private String Name;
    private String English_name;
    private String Other_name;

}
