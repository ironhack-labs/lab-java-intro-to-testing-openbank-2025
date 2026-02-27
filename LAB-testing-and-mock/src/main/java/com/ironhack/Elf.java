package com.ironhack;

public class Elf extends Player {
    private int speed = 10;

    public Elf(int health, int stength, int lives){
        super(health, stength, lives);
    }

    public int getSpeed() {
        return speed;
    }

    public void setSpeed(int speed) {
        this.speed = speed;
    }
}
