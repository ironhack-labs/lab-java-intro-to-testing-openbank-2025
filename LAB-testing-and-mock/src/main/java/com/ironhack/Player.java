package com.ironhack;

public class Player {
    private int health;
    private final int initialHealth;

    private int strength;
    private int lives;

    public Player(int health, int strength, int lives) {
        this.health = health;
        this.initialHealth = health;

        this.strength = strength;
        this.lives = lives;
    }

    public void decrementLive(){
        if(this.getLives() <= 0){
            System.out.println("This character is dead!");
        }
        else {
            this.setLives(this.getLives() - 1);
            this.setHealth(this.initialHealth);
        }
    }

    public void attack(Player playerToAttack){
        playerToAttack.setHealth(playerToAttack.getHealth() - this.getStrength());
    }

    public void checkHealth(){
        if(this.getHealth() <= 0){
            this.decrementLive();
        }
    }


    //getters
    public int getHealth() {
        return health;
    }

    public int getStrength() {
        return strength;
    }

    public int getLives() {
        return lives;
    }


    //setters
    public void setHealth(int health) {
        this.health = health;
    }

    public void setStrength(int strength) {
        this.strength = strength;
    }

    public void setLives(int lives) {
        this.lives = lives;
    }
}
