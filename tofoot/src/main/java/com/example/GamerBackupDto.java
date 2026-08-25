package com.example;

public class GamerBackupDto {
    private Gamer gamer;
    private Pace pace;
    private Defending defense;
    private Shooting shooting;
    private Passing passing;
    private Dribbling dribbling;
    private Physical physical;

    public GamerBackupDto() {}

    public GamerBackupDto(Gamer gamer, Pace pace, Defending defense, Shooting shooting, Passing passing, Dribbling dribbling, Physical physical) {
        this.gamer = gamer;
        this.pace = pace;
        this.defense = defense;
        this.shooting = shooting;
        this.passing = passing;
        this.dribbling = dribbling;
        this.physical = physical;
    }

    public Gamer getGamer() { return gamer; }
    public void setGamer(Gamer gamer) { this.gamer = gamer; }

    public Pace getPace() { return pace; }
    public void setPace(Pace pace) { this.pace = pace; }

    public Defending getDefense() { return defense; }
    public void setDefense(Defending defense) { this.defense = defense; }

    public Shooting getShooting() { return shooting; }
    public void setShooting(Shooting shooting) { this.shooting = shooting; }

    public Passing getPassing() { return passing; }
    public void setPassing(Passing passing) { this.passing = passing; }

    public Dribbling getDribbling() { return dribbling; }
    public void setDribbling(Dribbling dribbling) { this.dribbling = dribbling; }

    public Physical getPhysical() { return physical; }
    public void setPhysical(Physical physical) { this.physical = physical; }
}