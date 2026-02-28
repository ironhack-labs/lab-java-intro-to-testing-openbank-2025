package org.example;

public abstract class Player {
    private int health;
    private  int lives;
    private  int strength;
    private int initialHealth;

    public Player(int health, int strength, int lives){
        this.health=health;
        this.initialHealth=health;
        this.strength=strength;
        this.lives=lives;
    }

    public int getStrength(){
        return strength;
    }
    public  int getHealth(){
        return health;
    }
    public  int getLives(){
        return lives;
    }

    public void setStrength(int strength){
        this.strength=strength;
    }
    public void setHealth(int health){
        this.health=health;
    }
    public  void setLives(int lives){
        this.lives=lives;
    }

    public void decrementLive(){
        if(lives<=0){
            System.out.println("This player is dead");
            return;
        }

        lives--;
        health=initialHealth;
    }

    public void attack(Player playerToAttack){
        playerToAttack.setHealth(
                playerToAttack.getHealth() - this.strength
        );

        playerToAttack.checkHealth();
    }
    public void checkHealth() {
        if (health <= 0) {
            decrementLive();
        }
    }
}
