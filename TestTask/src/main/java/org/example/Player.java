package org.example;

public abstract class Player {
    private int health;
    private final int originalHealth;
    private int strength;
    private int lives;

    public Player(int health, int strength, int lives) {
        this.health = health;
        this.originalHealth = health;
        this.strength = strength;
        this.lives = lives;
    }

    public int getHealth() {
        return health;
    }

    public void setHealth(int health) {
        this.health = health;
    }

    public int getOriginalHealth() {
        return originalHealth;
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
        this.lives--;
        this.health = this.originalHealth;
        if (lives <= 0) {
            System.out.println(
                    "This character is dead"
            );
        }
    }

    /**
     * Attacks another player, decrementing their health by this player's strength.
     * * @param playerToAttack The target player.
     */
    public void attack(Player playerToAttack) {
        if (playerToAttack != null) {
            int currentTargetHealth = playerToAttack.getHealth();
            playerToAttack.setHealth(currentTargetHealth - this.strength);
            playerToAttack.checkHealth();
        }
    }

    /**
     * Attacks another player, decrementing their health by this player's strength.
     * * @param playerToAttack The target player.
     */
    public void checkHealth() {
        if (this.health <= 0) {
            decrementLive();
        }
    }
}
