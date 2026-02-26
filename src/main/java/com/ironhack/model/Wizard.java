package com.ironhack.model;

import com.ironhack.library.SpellLibrary;

public class Wizard extends Player{
    private String spell;
    private final SpellLibrary spellLibrary;

    public Wizard(int health, int strength, int lives, String spell, SpellLibrary spellLibrary) {
        super(health, strength, lives);
        this.spell = spell;
        this.spellLibrary = spellLibrary;
    }

    public Elf convertToElf() {
        return new Elf(
                this.getHealth(),
                this.getStrength(),
                this.getLives(),
                0
        );
    }

    public String castRandomSpell() {
        return "Casting " + spellLibrary.getRandomSpell();
    }

    public String getSpell() {
        return spell;
    }

    public void setSpell(String spell) {
        this.spell = spell;
    }
}
