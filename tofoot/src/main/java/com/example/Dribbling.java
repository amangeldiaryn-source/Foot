package com.example;

public class Dribbling {
    private Integer idDribbling;
    private Integer gamerId; // Внешний ключ, связывающий с таблицей gamers
    private Integer agility;
    private Integer balance;
    private Integer reactions;
    private Integer ballControl;
    private Integer dribbling;
    private Integer composure;
    private Double average;

    public Dribbling() {}
    // Конструктор для создания навыков (без idDribbling и average — их можно рассчитать)
    public Dribbling(Integer gamerId, Integer agility, Integer balance, Integer reactions,
                     Integer ballControl, Integer dribbling, Integer composure) {
        this.gamerId = gamerId;
        this.agility = agility;
        this.balance = balance;
        this.reactions = reactions;
        this.ballControl = ballControl;
        this.dribbling = dribbling;
        this.composure = composure;
        this.average = calculateAverage(); // Сразу считаем средний балл!
    }

    // Вспомогательный метод для автоматического расчета среднего значения в Java
    public double calculateAverage() {  
        double sum = agility + balance + reactions + ballControl + dribbling + composure;
        return Math.round((sum / 6.0) * 100.0) / 100.0;
    }
    // Геттеры и Сеттеры
    public Integer getIdDribbling() { return idDribbling; }
    public void setIdDribbling(Integer idDribbling) { this.idDribbling = idDribbling; }

    public Integer getGamerId() { return gamerId; }
    public void setGamerId(Integer gamerId) { this.gamerId = gamerId; }

    public Integer getAgility() { return agility; }
    public void setAgility(Integer agility) { this.agility = agility; }

    public Integer getBalance() { return balance; }
    public void setBalance(Integer balance) { this.balance = balance; }

    public Integer getReactions() { return reactions; }
    public void setReactions(Integer reactions) { this.reactions = reactions; }

    public Integer getBallControl() { return ballControl; }
    public void setBallControl(Integer ballControl) { this.ballControl = ballControl; }

    public Integer getDribbling() { return dribbling; }
    public void setDribbling(Integer dribbling) { this.dribbling = dribbling; }

    public Integer getComposure() { return composure; }
    public void setComposure(Integer composure) { this.composure = composure; }

    public Double getAverage() { return average; }
    public void setAverage(Double average) { this.average = average; }

    @Override
    public String toString() {
        return "Dribbling{" +
                "idDribbling=" + idDribbling +
                ", gamerId=" + gamerId +
                ", agility=" + agility +
                ", balance=" + balance +
                ", reactions=" + reactions +
                ", ballControl=" + ballControl +
                ", dribbling=" + dribbling +
                ", composure=" + composure +
                ", average=" + average +
                '}';
    }

    
}
