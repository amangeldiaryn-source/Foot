package com.example;

public class Passing {
    private Integer idPassing;
    private Integer gamerId; // Внешний ключ, связывающий с таблицей gamers
    private Integer vision;
    private Integer crossing;
    private Integer freeKickAccuracy;
    private Integer shortPassing;
    private Integer longPassing;
    private Integer curve;
    private Double average;

    public Passing() {}

    // Конструктор для создания навыков (без idPassing и average — их можно рассчитать)
    public Passing(Integer gamerId, Integer vision, Integer crossing, 
                   Integer freeKickAccuracy, Integer shortPassing, 
                   Integer longPassing, Integer curve) {
        this.gamerId = gamerId;
        this.vision = vision;
        this.crossing = crossing;
        this.freeKickAccuracy = freeKickAccuracy;
        this.shortPassing = shortPassing;
        this.longPassing = longPassing;
        this.curve = curve;
        this.average = calculateAverage(); // Сразу считаем средний балл!
    }

    // Вспомогательный метод для автоматического расчета среднего значения в Java
    public double calculateAverage() {
        double sum = vision + crossing + freeKickAccuracy + shortPassing + longPassing + curve;
        return Math.round((sum / 6.0) * 100.0) / 100.0;
    }

    // Геттеры и Сеттеры
    public Integer getIdPassing() { return idPassing; }
    public void setIdPassing(Integer idPassing) { this.idPassing = idPassing; }

    public Integer getGamerId() { return gamerId; }
    public void setGamerId(Integer gamerId) { this.gamerId = gamerId; }

    public Integer getVision() { return vision; }
    public void setVision(Integer vision) { this.vision = vision; }

    public Integer getCrossing() { return crossing; }
    public void setCrossing(Integer crossing) { this.crossing = crossing; }

    public Integer getFreeKickAccuracy() { return freeKickAccuracy; }
    public void setFreeKickAccuracy(Integer freeKickAccuracy) { this.freeKickAccuracy = freeKickAccuracy; }

    public Integer getShortPassing() { return shortPassing; }
    public void setShortPassing(Integer shortPassing) { this.shortPassing = shortPassing; }

    public Integer getLongPassing() { return longPassing; }
    public void setLongPassing(Integer longPassing) { this.longPassing = longPassing; }

    public Integer getCurve() { return curve; }
    public void setCurve(Integer curve) { this.curve = curve; }

    public Double getAverage() { return average; }
    public void setAverage(Double average) { this.average = average; }

    @Override
    public String toString() {
        return "Passing{" +
                "gamerId=" + gamerId +
                ", vision=" + vision +
                ", shortPassing=" + shortPassing +
                ", longPassing=" + longPassing +
                ", average=" + average +
                '}';
    }
}