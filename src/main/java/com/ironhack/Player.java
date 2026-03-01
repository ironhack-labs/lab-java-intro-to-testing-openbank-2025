package com.ironhack;

public class Player {
    private  int health;
    private int strength;
    private int lives;
    private final int initialHealth;

    public Player(int health, int strength, int lives){

        setHealth(health);
        setStrength(strength);
        setLives(lives);
        this.initialHealth = health;
    }




    public void decrementLive() {
        this.lives--;
        if (this.lives > 0) {
            this.health = this.initialHealth;
        } else {
            System.out.println("This character is dead");
        }
    }

    public void attack(Player playerToAttack){
        playerToAttack.setHealth(playerToAttack.getHealth() - this.strength);
        playerToAttack.checkHealth();



    }

    public void checkHealth() {
        if (this.health <= 0) {
            decrementLive();
        }
    }






    public int getHealth() {
        return health;
    }

    public void setHealth(int health) {
        this.health = health;
    }


    public int getLives() {
        return lives;
    }

    public void setLives(int lives) {
        this.lives = lives;
    }


    public int getStrength() {
        return strength;
    }

    public void setStrength(int strength) {
        this.strength = strength;
    }
}
