package com.example;
public class Defending {
    private Integer idDefending;
    private Integer gamerId; // Внешний ключ, связывающий с таблицей gamers
    private Integer interceptions;
    private Integer headingAccuracy;
    private Integer defensiveAwareness;
    private Integer standingTackle;
    private Integer slidingTackle;
    private Double average;

    public Defending() {}
    // Конструктор для создания навыков (без idDefending и average — их можно рассчитать)
    public Defending(Integer gamerId, Integer interceptions, Integer headingAccuracy,
                     Integer defensiveAwareness, Integer standingTackle, Integer slidingTackle) {
        this.gamerId = gamerId;
        this.interceptions = interceptions;
        this.headingAccuracy = headingAccuracy;
        this.defensiveAwareness = defensiveAwareness;
        this.standingTackle = standingTackle;
        this.slidingTackle = slidingTackle;
        this.average = calculateAverage(); // Сразу считаем средний балл!
    }

    private double calculateAverage() {
        double sum = interceptions + headingAccuracy + defensiveAwareness + standingTackle + slidingTackle;
        return Math.round((sum / 5.0) * 100.0) / 100.0;
    }

    // Геттеры и Сеттеры
    public Integer getIdDefending() { return idDefending; } 
    public void setIdDefending(Integer idDefending) { this.idDefending = idDefending; }

    public Integer getGamerId() { return gamerId; }
    public void setGamerId(Integer gamerId) { this.gamerId = gamerId; }

    public Integer getInterceptions() { return interceptions; }
    public void setInterceptions(Integer interceptions) { this.interceptions = interceptions; }

    public Integer getHeadingAccuracy() { return headingAccuracy; }
    public void setHeadingAccuracy(Integer headingAccuracy) { this.headingAccuracy = headingAccuracy; }

    public Integer getDefensiveAwareness() { return defensiveAwareness; }
    public void setDefensiveAwareness(Integer defensiveAwareness) { this.defensiveAwareness = defensiveAwareness; }

    public Integer getStandingTackle() { return standingTackle; }
    public void setStandingTackle(Integer standingTackle) { this.standingTackle = standingTackle; }

    public Integer getSlidingTackle() { return slidingTackle; }
    public void setSlidingTackle(Integer slidingTackle) { this.slidingTackle = slidingTackle; }

    public Double getAverage() { return average; }
    public void setAverage(Double average) { this.average = average; }

    @Override
    public String toString() {
        return "Defending{" +
                "idDefending=" + idDefending +
                ", gamerId=" + gamerId +
                ", interceptions=" + interceptions +
                ", headingAccuracy=" + headingAccuracy +
                ", defensiveAwareness=" + defensiveAwareness +
                ", standingTackle=" + standingTackle +
                ", slidingTackle=" + slidingTackle +
                ", average=" + average +
                '}';
    }
}
