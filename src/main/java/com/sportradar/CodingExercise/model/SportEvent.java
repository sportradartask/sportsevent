package com.sportradar.CodingExercise.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table (name = "sport_event")
@AllArgsConstructor
@NoArgsConstructor
public class SportEvent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private int season;
    private String status;
    private LocalTime timeVenueUTC;
    private LocalDate dateVenue;
    private String stadium;
    @ManyToOne
    private Team homeTeam;
    @ManyToOne
    private Team awayTeam;
    @OneToOne
    private Result result;
    private Stage stage;
    private String group;
    private String originCompetitionId;
    private String originCompetitionName;
}