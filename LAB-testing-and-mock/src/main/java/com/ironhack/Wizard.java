package com.ironhack;

import java.util.concurrent.ThreadLocalRandom;

public class Wizard extends Player implements SpellLibrary {
    private String spell;
    private SpellLibrary spellLibrary;

    public Wizard(int health, int strengt, int lives){
        super(health, strengt, lives);
    }

    public Elf convertToElf(){
        Elf elf = new Elf(this.getHealth(), this.getStrength(), this.getLives());
        return elf;
    }

    @Override
    public String getRandomSpell(){
        int randomInt = ThreadLocalRandom.current().nextInt(0, 2);
        String spell;
        if(randomInt == 0){
            spell = "Staff Hit";
        }
        else {
            spell = "Fireball";
        }
        return spell;
    }

    public String castRandomSpell(){
        return "Casting " + spellLibrary.getRandomSpell();
    }
}
