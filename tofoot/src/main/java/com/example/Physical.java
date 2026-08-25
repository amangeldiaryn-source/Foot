package com.example;

public class Physical {
    private Integer idPhysical;
    private Integer gamerId; // Внешний ключ, связывающий с таблицей gamers
    private Integer jumping;
    private Integer stamina;
    private Integer strength;
    private Integer aggression;
    private Double average;

    public Physical() {}
    // Конструктор для создания навыков (без idPhysical и average — их можно рассчитать)
    public Physical(Integer gamerId, Integer jumping, Integer stamina, Integer strength, Integer aggression) {
        this.gamerId = gamerId;
        this.jumping = jumping;
        this.stamina = stamina;
        this.strength = strength;
        this.aggression = aggression;
        this.average = calculateAverage(); // Сразу считаем средний балл!
    }

    private double calculateAverage() {
        double sum = jumping + stamina + strength + aggression;
        return Math.round((sum / 4.0) * 100.0) / 100.0;
    }

    // Геттеры и Сеттеры
    public Integer getIdPhysical() { return idPhysical; }
    public void setIdPhysical(Integer idPhysical) { this.idPhysical = idPhysical; }
    
    public Integer getGamerId() { return gamerId; }
    public void setGamerId(Integer gamerId) { this.gamerId = gamerId; }
    
    public Integer getJumping() { return jumping; }
    public void setJumping(Integer jumping) { this.jumping = jumping; }
    
    public Integer getStamina() { return stamina; }
    public void setStamina(Integer stamina) { this.stamina = stamina; }
    
    public Integer getStrength() { return strength; }
    public void setStrength(Integer strength) { this.strength = strength; }
    
    public Integer getAggression() { return aggression; }
    public void setAggression(Integer aggression) { this.aggression = aggression; }
    
    public Double getAverage() { return average; }
    public void setAverage(Double average) { this.average = average; }

    @Override
    public String toString() {
        return "Physical{" +
                "idPhysical=" + idPhysical +
                ", gamerId=" + gamerId +
                ", jumping=" + jumping +
                ", stamina=" + stamina +
                ", strength=" + strength +
                ", aggression=" + aggression +
                ", average=" + average +
                '}';
    }
}