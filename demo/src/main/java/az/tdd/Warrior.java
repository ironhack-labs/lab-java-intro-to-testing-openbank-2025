package az.tdd;

public class Warrior extends Player {

    private double force;

    public Warrior(double health, double strength, int lives) {
        super(health, strength, lives);
    }

    public Elf convertToElf(){

        return new Elf(getHealth(), getStrength(), getLives());

    }

}
