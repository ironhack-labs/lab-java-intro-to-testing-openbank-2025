package com.ironhack;

public abstract class Player {
    private int health;
    private int strength;
    private int lives;
    private int currentHealth;





    public Player(int health, int strength, int lives) {
        if (health < 0 || strength < 0 || lives < 0) {
            throw new IllegalArgumentException("Health, strength, and lives must be non-negative.");
        }
        this.health = health;
        this.strength = strength;
        this.lives = lives;
        this.currentHealth = health;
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





    public void decremenetLives() {
        lives--;
        if (lives >0) {
           health = currentHealth;
        } else {
            System.out.println("Game Over");
        }


    }

    public void attack(Player playerToAttack) {
       if (playerToAttack == null) {
           throw new IllegalArgumentException("Player to attack cannot be null.");
       }
        playerToAttack.health -= strength;
        playerToAttack.checkHealth();




    }

    public void checkHealth() {
       if (health <= 0) {
              decremenetLives();
       }
    }
}
