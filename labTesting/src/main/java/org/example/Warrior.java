package org.example;

public class Warrior extends Player{
    private int force;

    public Warrior(int health, int strength, int lives, int force) {
        super(health, strength, lives);
        this.force = force;
    }

    public void setForce(int force) {
        this.force = force;
    }

    public int getForce() {
        return force;
    }

    public Elf convertToElf(){
        //let's set speed of warrior with this formula
        int speed=getForce()*2;
        return new Elf(getHealth(),getStrength(),getLives(),speed);
    }
}
