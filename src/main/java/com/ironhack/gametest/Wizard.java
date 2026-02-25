package com.ironhack.gametest;

/**
 * Magic user character.
 */
public class Wizard extends Player {

    private String spell;
    private final SpellLibrary spellLibrary;

    public Wizard(int health, int strength, int lives, String spell, SpellLibrary spellLibrary) {
        super(health, strength, lives);
        this.spell = spell;
        this.spellLibrary = spellLibrary;
    }

    public String getSpell() {
        return spell;
    }

    public void setSpell(String spell) {
        this.spell = spell;
    }

    /**
     * Converts this Wizard into an Elf.
     *
     * @return new Elf instance
     */
    public Elf convertToElf() {
        Elf elf = new Elf(health, strength, lives, 8); // wizards become fast elves
        elf.setHealth(health);
        elf.setStrength(strength / 2); // lose some power
        return elf;
    }

    /**
     * Casts a random spell using the injected SpellLibrary.
     *
     * @return message describing the cast
     */
    public String castRandomSpell() {
        String randomSpell = spellLibrary.getRandomSpell();
        return "Casting " + randomSpell;
    }
}

