package org.example;

public class Wizard extends Player {
    private String spell;
    private SpellLibrary spellLibrary;

    public Wizard(int health, int strength, int lives, String spell) {
        super(health, strength, lives);
        this.spell = spell;
    }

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

    public void setSpellLibrary(SpellLibrary spellLibrary) {
        this.spellLibrary = spellLibrary;
    }

    /**
     * Converts this Wizard instance into an Elf.
     * * @return A new Elf instance with matching properties.
     */
    public Elf convertToElf() {
        int defaultElfSpeed = 12;
        return new Elf(this.getHealth(), this.getStrength(), this.getLives(), defaultElfSpeed);
    }

    /**
     * Casts a random spell using the injected SpellLibrary interface.
     * * @return A string indicating the spell being cast.
     */
    public String castRandomSpell() {
        if (spellLibrary == null) {
            return "No spell library available!";
        }
        return "Casting " + spellLibrary.getRandomSpell();
    }
}