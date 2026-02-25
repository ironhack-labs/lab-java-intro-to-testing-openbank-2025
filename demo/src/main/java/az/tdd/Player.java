package az.tdd;

public abstract class Player {

    private double health = 100.0;
    private double strength = 100.0;
    private int lives = 5;


    


    public Player(double health, double strength, int lives) {
        this.health = health;
        this.strength = strength;
        this.lives = lives;
    }


    public void decrementLive(){

        if(lives>0){
            lives--;
            health = 100.0;

        }
        else{System.out.println("you dead");}

    }

    public void attack(Player playerToAttack){//() icindeki cani azalacaq playerdi

        playerToAttack.setHealth(playerToAttack.getHealth()-strength);

    }


    public void checkHealth(){
        if(health<=0){

            this.decrementLive();

        }
    }

    public double getHealth() {
        return health;
    }
    public void setHealth(double health) {
        this.health = health;
    }
    public double getStrength() {
        return strength;
    }
    public void setStrength(double strength) {
        this.strength = strength;
    }
    public int getLives() {
        return lives;
    }
    public void setLives(int lives) {
        this.lives = lives;
    }

    
}
