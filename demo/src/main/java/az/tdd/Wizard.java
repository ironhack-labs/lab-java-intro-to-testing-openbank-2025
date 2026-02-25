package az.tdd;

public class Wizard extends Player {

    private String spell;

    private SpellLibrary spellLibrary;


    public Wizard(double health, double strength, int lives) {
        super(health, strength, lives);
    }

    public Elf convertToElf(){
        return new Elf(getHealth(), getStrength(), getLives());
    }

    public String castRandomSpell(){

        spellLibrary.getRandomSpell();

        return "Casting " + spellLibrary.getRandomSpell();

    }






}
