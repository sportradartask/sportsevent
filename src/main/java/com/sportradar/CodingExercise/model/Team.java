package com.sportradar.CodingExercise.model;

import jakarta.persistence.*;

@Entity
@Table (name = "team")
public class Team {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String officialName;
    private String slug;
    private String abbreviation;
    private String teamCountryCode;
    private String stagePosition;


}
