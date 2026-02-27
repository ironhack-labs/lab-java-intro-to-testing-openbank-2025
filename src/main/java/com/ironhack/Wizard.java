package com.ironhack;

public class Wizard extends Player {
    private int spell;

    private SpellLibrary spellLibrary;


    public Wizard(int health, int strength, int lives,int spell, SpellLibrary spellLibrary) {
        super(health, strength, lives);
        this.spell = spell;
        this.spellLibrary = spellLibrary;
    }

    public int getSpell() {
        return spell;
    }

    public void setSpell(int spell) {
        this.spell = spell;
    }

    public Elf convertToElf() {
        return new Elf(getHealth(),getStrength(),getLives(),11);

    }

    public String castSpell() {
        return "Casting spell with power " + spellLibrary.getRandomSpell();
    }
}
