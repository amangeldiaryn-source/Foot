package com.example;

public class Pace {
    private Integer idPace;
    private Integer gamerId; // Внешний ключ, связывающий с таблицей gamers
    private Integer acceleration;
    private Integer sprintSpeed;
    private Double average;
    
    public Pace() {}
    // Конструктор для создания навыков (без idPace и average — их можно рассчитать)
    public Pace(Integer gamerId, Integer acceleration, Integer sprintSpeed) {
        this.gamerId = gamerId;
        this.acceleration = acceleration;
        this.sprintSpeed = sprintSpeed;
        this.average = calculateAverage(); // Сразу считаем средний балл!
    }

    private double calculateAverage() {
        double sum = acceleration + sprintSpeed;
        return Math.round((sum / 2.0) * 100.0) / 100.0;
    }

    // Геттеры и Сеттеры
    public Integer getIdPace() { return idPace; }
    public void setIdPace(Integer idPace) { this.idPace = idPace; }

    public Integer getGamerId() { return gamerId; }
    public void setGamerId(Integer gamerId) { this.gamerId = gamerId; }

    public Integer getAcceleration() { return acceleration; }
    public void setAcceleration(Integer acceleration) { this.acceleration = acceleration; }

    public Integer getSprintSpeed() { return sprintSpeed; }
    public void setSprintSpeed(Integer sprintSpeed) { this.sprintSpeed = sprintSpeed; }

    public Double getAverage() { return average; }
    public void setAverage(Double average) { this.average = average; }
    @Override
    public String toString() {
        return "Pace{" +
                "idPace=" + idPace +
                ", gamerId=" + gamerId +
                ", acceleration=" + acceleration +
                ", sprintSpeed=" + sprintSpeed +
                ", average=" + average +
                '}';
    }
}
