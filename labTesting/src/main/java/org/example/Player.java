package org.example;

public abstract class Player {
    private int health;
    private int strength;
    private int lives;
    final private int originalHealth;


    public Player(int health, int strength, int lives) {
        this.health = health;
        this.strength = strength;
        this.lives = lives;
        this.originalHealth = health;
    }
    public int getHealth() {
        return health;
    }

    public int getStrength() {
        return strength;
    }

    public int getLives() {
        return lives;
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

    public void decrementLive(){
        if(lives<0) return;
        lives--;
        if(lives<=0){
            System.out.println("This character is dead");
            lives=0;
            health=0;
        }
        else{
            health=originalHealth;
        }

    }
    public void attack(Player playerToAttack){
        if(playerToAttack== null) return;
        if(playerToAttack.getLives()<=0) return;
        playerToAttack.setHealth(playerToAttack.getHealth()-strength);
        playerToAttack.checkHealth();
    }
    public void checkHealth(){
        if(health<=0){
            decrementLive();
        }
    }
}
