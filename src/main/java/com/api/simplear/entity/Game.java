package com.api.simplear.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Table(name = "game")
@AllArgsConstructor
public class Game {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Getter
    @Setter
    private Long id;

    @Column(nullable = false)
    @Getter
    @Setter
    private String title;

    @Column(nullable = false)
    @Getter
    @Setter
    private String location;

    @Column(nullable = false)
    @Getter
    @Setter
    private String organizer;

    @Column(nullable = false)
    @Getter
    @Setter
    private String startDate;

    @Column(nullable = false)
    @Getter
    @Setter
    private String endDate;

    @Column(nullable = false)
    @Getter
    @Setter
    private String startTime;

    @Column(nullable = false)
    @Getter
    @Setter
    private String endTime;

    @Column(nullable = false)
    @Getter
    @Setter
    private BigDecimal fee;

    @Column(nullable = false)
    @Getter
    @Setter
    private String description;

    public Game() {}
}
