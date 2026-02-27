package com.ironhack;

public class Warrior extends Player {
    private int force;

    public Warrior(int health, int strength, int lives){
        super(health, strength, lives);
    }

    public Elf convertToElf(){
        Elf elf = new Elf(this.getHealth(), this.getStrength(), this.getLives());
        return elf;
    }
}
