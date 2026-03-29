package com.sportradar.CodingExercise.model;

import jakarta.persistence.*;

@Entity
@Table (name = "result")
public class Result {

    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;
    private int homeGoals;
    private int awayGoals;
    private String winner;
    private String message;
    private String[] goals;
    private String[] yellowCards;
    private String[] secondYellowCards;
    private String[] directRedCards;
}
