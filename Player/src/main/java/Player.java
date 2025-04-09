public abstract class Player {
    private int health;
    private int strength;
    private int lives;
    private int initialHealth;

    public Player(int health, int strength, int lives) {
        setHealth(health);
        setStrength(strength);
        setLives(lives);
        setInitialHealth();
    }

    public int getHealth() {
        return health;
    }

    private void setInitialHealth() {
        setHealth(health);
    }

    public int getInitialHealth() {
        return initialHealth;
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
        if (getLives() <= 0) {
            System.out.println("This character is dead");
        } else {
            setLives(getLives() - 1);
            setLives(getInitialHealth());
        }
    }

    public void attack(Player playerToAttack) {
        playerToAttack.setHealth(getStrength());
    }

    public void checkHealth() {
        if (getHealth() <= 0) {
            decrementLive();
        }
    }
}
