package org.example;

public abstract class Player {
    protected int health, strength, lives, originalHealth;

    public Player(int health, int strength, int lives) {
        this.health = health;
        this.originalHealth = health;
        this.strength = strength;
        this.lives = lives;
    }
    public int getHealth(){
        return this.health;
    }

    public int getOriginalHealth() {
        return this.originalHealth;
    }

    public int getLives() {
        return this.lives;
    }

    public int getStrength() {
        return this.strength;
    }

    public void setHealth(int health) {
        this.health = health;
    }

    public void setStrength(int strength) {
        this.strength = strength;
    }

    public void setLives(int lives) {
        this.lives = lives;
    }

    public void setOriginalHealth(int originalHealth) {
        this.originalHealth = originalHealth;
    }

    public void decrementLive() {
        this.lives--;
        this.health = originalHealth;
        if (this.lives <= 0) System.out.println("This character is dead");
    }

    public void attack(Player target) {
        target.setHealth(target.getHealth() - this.strength);
    }

    public void checkHealth() {
        if (this.health <= 0) decrementLive();
    }
}
