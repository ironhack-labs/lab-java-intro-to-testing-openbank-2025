package com.ironhack;

public class Player {
    public int health;
    public int strength;
    public int lives;
    public final int maxHealth;

        public Player(int health, int strength, int lives) {
            this.health = health;
            this.strength = strength;
            this.lives = lives;
            this.maxHealth = health;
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

        public void decrementLive() {
            lives--;
            if (lives <= 0) {
                System.out.println("This character is dead");
            } else {
                health = maxHealth;
            }
        }

        public void attack(Player playerToAttack) {
            playerToAttack.health -= this.strength;
            playerToAttack.checkHealth();
        }

        public void checkHealth() {
            if (health <= 0) {
                decrementLive();
            }
        }
}
