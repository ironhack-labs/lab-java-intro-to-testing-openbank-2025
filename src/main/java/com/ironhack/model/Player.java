package com.ironhack.model;

public abstract class Player {
    private final int INITIAL_HEALTH;
    private int health;
    private int strength;
    private int lives;

    public Player(int health, int strength, int lives) {
        this.INITIAL_HEALTH = health;
        this.health = health;
        this.strength = strength;
        this.lives = lives;
    }

    private void decrementLive() {
        this.lives--;
        this.health = this.INITIAL_HEALTH;

        if (this.lives <= 0) {
            System.out.println("This character is dead");
        }
    }

    public void attack(Player playerToAttack) {
        if (playerToAttack == null) {
            throw new IllegalArgumentException("Player cannot be null");
        }
        playerToAttack.health -= this.strength;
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

    public int getStrength() {
        return strength;
    }

    public void setStrength(int strength) {
        this.strength = strength;
    }

    public int getLives() {
        return lives;
    }

    public void setLives(int lives) {
        this.lives = lives;
    }
}
