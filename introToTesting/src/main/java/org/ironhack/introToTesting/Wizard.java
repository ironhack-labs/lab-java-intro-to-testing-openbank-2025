package org.ironhack.introToTesting;

public class Wizard extends Player {

    private SpellLibrary spellLibrary;

    public Wizard(int health, int strength, int lives, SpellLibrary spellLibrary) {
        super(health, strength, lives);
        this.spellLibrary = spellLibrary;
    }

    public Elf convertToElf() {
        return new Elf(getHealth(), getStrength(), getLives(), 20);
    }

    public String castRandomSpell() {
        return "Casting " + spellLibrary.getRandomSpell();
    }
}
