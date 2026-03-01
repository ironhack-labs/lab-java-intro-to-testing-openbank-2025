package com.ironhack;

public class Elf extends Player {
    private int speed;

    public Elf(int health, int strength , int lives , int speed){
        super(health, strength, lives);
        this.speed = speed;

    }

    public int getSpeed(){
        return speed;
    }
    public void getSpeed (int speed){
        this.speed =speed;
    }


}
