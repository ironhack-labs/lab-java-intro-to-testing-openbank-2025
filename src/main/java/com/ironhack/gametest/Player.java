package com.ironhack.gametest;

/**
 * Abstract base class representing a player/character in a game.
 */
public abstract class Player {

    protected int health;
    protected final int maxHealth;   // used to restore health on respawn
    protected int strength;
    protected int lives;

    /**
     * Creates a new player with given parameters.
     *
     * @param health   initial and max health
     * @param strength attack power
     * @param lives    number of lives
     */
    protected Player(int health, int strength, int lives) {
        if (health <= 0 || strength < 0 || lives <= 0) {
            throw new IllegalArgumentException("Invalid initial values");
        }
        this.health = health;
        this.maxHealth = health;
        this.strength = strength;
        this.lives = lives;
    }

    // Getters & Setters
    public int getHealth() { return health; }
    public void setHealth(int health) { this.health = health; }

    public int getStrength() { return strength; }
    public void setStrength(int strength) { this.strength = strength; }

    public int getLives() { return lives; }
    public void setLives(int lives) { this.lives = lives; }

    /**
     * Decrements lives by 1 and restores health to maxHealth.
     * Prints message if no lives remain.
     */
    public void decrementLive() {
        lives--;
        if (lives > 0) {
            health = maxHealth;
        } else {
            System.out.println("This character is dead");
        }
    }

    /**
     * Attacks another player, reducing their health by this player's strength.
     *
     * @param playerToAttack target player
     */
    public void attack(Player playerToAttack) {
        if (playerToAttack == null) return;
        playerToAttack.health -= this.strength;
        playerToAttack.checkHealth();
    }

    /**
     * Checks if health <= 0 → calls decrementLive() if true.
     */
    public void checkHealth() {
        if (health <= 0) {
            decrementLive();
        }
    }
}