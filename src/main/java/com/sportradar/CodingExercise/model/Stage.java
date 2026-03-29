package com.sportradar.CodingExercise.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table (name = "stage")
public class Stage {

    @Id
    private String id;
    private String name;
    private int ordering;
}
