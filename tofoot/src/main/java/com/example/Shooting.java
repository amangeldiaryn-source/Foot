package com.example;

public class Shooting {
    private Integer idShooting;
    private Integer gamerId; // Внешний ключ, связывающий с таблицей gamers
    private Integer finishing;
    private Integer shotPower;
    private Integer longShots;
    private Integer volleys;
    private Integer penalties;
    private Integer positioning;
    // Среднее значение навыков ударом
    private Double average;

    public Shooting() {}

    // Конструктор для создания навыков (без idShooting и average — их можно рассчитать)
    public Shooting(Integer gamerId, Integer finishing, Integer shotPower,
                    Integer longShots, Integer volleys, Integer penalties, Integer positioning) {
        this.gamerId = gamerId;
        this.finishing = finishing;
        this.shotPower = shotPower;
        this.longShots = longShots;
        this.volleys = volleys;
        this.penalties = penalties;
        this.positioning = positioning;
        this.average = calculateAverage(); // Сразу считаем средний балл!
    }

    public double calculateAverage(){
        double sum = finishing + shotPower + longShots + volleys + penalties + positioning;
        return Math.round((sum / 6.0) * 100.0) / 100.0;
    }

    // Геттеры и Сеттеры
    public Integer getIdShooting() { return idShooting; }
    public void setIdShooting(Integer idShooting) { this.idShooting = idShooting; }
    public Integer getGamerId() { return gamerId; }
    public void setGamerId(Integer gamerId) { this.gamerId = gamerId; }
    public Integer getFinishing() { return finishing; }
    public void setFinishing(Integer finishing) { this.finishing = finishing; }
    public Integer getShotPower() { return shotPower; }
    public void setShotPower(Integer shotPower) { this.shotPower = shotPower; }
    public Integer getLongShots() { return longShots; }
    public void setLongShots(Integer longShots) { this.longShots = longShots; }
    public Integer getVolley() { return volleys; }
    public void setVolley(Integer volleys) { this.volleys = volleys; }
    public Integer getPenalties() { return penalties; }
    public void setPenalties(Integer penalties) { this.penalties = penalties; }
    public Integer getPositioning() { return positioning; }
    public void setPositioning(Integer positioning) { this.positioning = positioning; }
    public Double getAverage() { return average; }
    public void setAverage(Double average) { this.average = average; }

    @Override
    public String toString() {
        return "Shooting{" +
                "idShooting=" + idShooting +
                ", gamerId=" + gamerId +
                ", finishing=" + finishing +
                ", shotPower=" + shotPower +
                ", longShots=" + longShots +
                ", volleys=" + volleys +
                ", penalties=" + penalties +
                ", positioning=" + positioning +
                ", average=" + average +
                '}';
    }

}