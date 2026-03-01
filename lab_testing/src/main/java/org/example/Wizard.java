package org.example;

public class Wizard extends Player {
    private SpellLibrary spellLibrary;
    private String spell;
    public Wizard(int h, int s, int l, String spell, SpellLibrary lib) {
        super(h, s, l);
        this.spellLibrary = lib;
        this.spell = spell;

    }

    public String castRandomSpell() {
        return "Casting " + spellLibrary.getRandomSpell();
    }
}
