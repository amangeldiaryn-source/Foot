package com.example;

import java.sql.Timestamp;

public class Gamer {
    private Integer id;
    private String name;
    private Integer overallRating;
    private Integer potential;
    private Integer age;
    private Integer height;
    private String club;
    private Timestamp createdAt;

    // Конструктор по умолчанию
    public Gamer() {}

    // Конструктор для создания нового игрока (без ID, его сгенерирует Postgres)
    public Gamer(String name, Integer overallRating, Integer potential, Integer age, Integer height, String club) {
        this.name = name;
        this.overallRating = overallRating;
        this.potential = potential;
        this.age = age;
        this.height = height;
        this.club = club;
    }

    // Геттеры и Сеттеры
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Integer getOverallRating() { return overallRating; }
    public void setOverallRating(Integer overallRating) { this.overallRating = overallRating; }

    public Integer getPotential() { return potential; }
    public void setPotential(Integer potential) { this.potential = potential; }

    public Integer getAge() { return age; }
    public void setAge(Integer age) { this.age = age; }

    public Integer getHeight() { return height; }
    public void setHeight(Integer height) { this.height = height; }

    public String getClub() { return club; }
    public void setClub(String club) { this.club = club; }

    public Timestamp getCreatedAt() { return createdAt; }
    public void setCreatedAt(Timestamp createdAt) { this.createdAt = createdAt; }

    @Override
    public String toString() {
        return "Gamer{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", rating=" + overallRating +
                ", club='" + club + '\'' +
                '}';
    }

    
}