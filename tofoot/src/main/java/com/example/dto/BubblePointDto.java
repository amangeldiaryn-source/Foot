package com.example.dto;

public class BubblePointDto {
    private String playerName;
    private int x; // Возраст (age)
    private int y; // Потенциал (potential)
    private double r; // Размер пузыря (overallRating / 5.0)

    public BubblePointDto(String playerName, int age, int potential, int overallRating) {
        this.playerName = playerName;
        this.x = age;
        this.y = potential;
        this.r = overallRating / 5.0;
    }

    // Геттеры
    public String getPlayerName() { return playerName; }
    public int getX() { return x; }
    public int getY() { return y; }
    public double getR() { return r; }
}