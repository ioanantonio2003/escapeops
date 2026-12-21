package com.antonio.escapeops.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "room_storylines")
public class RoomStoryline {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "synopsis", nullable = false, length = 1000)
    private String synopsis;

    @Column(name = "lore_author", nullable = false, length = 100)
    private String loreAuthor;

    @Column(name = "age_rating", nullable = false, length = 20)
    private String ageRating;

    public RoomStoryline() {
    }

    public RoomStoryline(String synopsis, String loreAuthor, String ageRating) {
        this.synopsis = synopsis;
        this.loreAuthor = loreAuthor;
        this.ageRating = ageRating;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getSynopsis() {
        return synopsis;
    }

    public void setSynopsis(String synopsis) {
        this.synopsis = synopsis;
    }

    public String getLoreAuthor() {
        return loreAuthor;
    }

    public void setLoreAuthor(String loreAuthor) {
        this.loreAuthor = loreAuthor;
    }

    public String getAgeRating() {
        return ageRating;
    }

    public void setAgeRating(String ageRating) {
        this.ageRating = ageRating;
    }
}
