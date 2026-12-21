package com.antonio.escapeops.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "escape_rooms")
public class EscapeRoom {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name", nullable = false, unique = true, length = 100)
    private String name;

    @Column(name = "theme", nullable = false, length = 100)
    private String theme;

    @Enumerated(EnumType.STRING)
    @Column(name = "difficulty", nullable = false, length = 20)
    private Difficulty difficulty;

    @Column(name = "max_players", nullable = false)
    private Integer maxPlayers;

    @Column(name = "duration_minutes", nullable = false)
    private Integer durationMinutes;

    @Column(name = "active", nullable = false)
    private boolean active = true;

    @OneToOne(cascade = CascadeType.ALL, optional = false)
    @JoinColumn(name = "storyline_id", nullable = false, unique = true)
    private RoomStoryline storyline;

    public EscapeRoom() {
    }

    public EscapeRoom(
            String name,
            String theme,
            Difficulty difficulty,
            Integer maxPlayers,
            Integer durationMinutes,
            boolean active,
            RoomStoryline storyline
    ) {
        this.name = name;
        this.theme = theme;
        this.difficulty = difficulty;
        this.maxPlayers = maxPlayers;
        this.durationMinutes = durationMinutes;
        this.active = active;
        this.storyline = storyline;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getTheme() {
        return theme;
    }

    public void setTheme(String theme) {
        this.theme = theme;
    }

    public Difficulty getDifficulty() {
        return difficulty;
    }

    public void setDifficulty(Difficulty difficulty) {
        this.difficulty = difficulty;
    }

    public Integer getMaxPlayers() {
        return maxPlayers;
    }

    public void setMaxPlayers(Integer maxPlayers) {
        this.maxPlayers = maxPlayers;
    }

    public Integer getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(Integer durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public RoomStoryline getStoryline() {
        return storyline;
    }

    public void setStoryline(RoomStoryline storyline) {
        this.storyline = storyline;
    }
}
