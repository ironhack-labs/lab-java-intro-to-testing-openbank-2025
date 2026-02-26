package org.example;

public class Wizard extends Player  {
    private String speel;
    private SpellLibrary spellLibrary;

    public Wizard(int health, int strength, int lives, String speel) {
        super(health, strength, lives);
        this.speel = speel;
    }
    public Wizard(int health, int strength, int lives, String speel, SpellLibrary spellLibrary) {
        super(health, strength, lives);
        this.speel = speel;
        this.spellLibrary = spellLibrary;
    }

    public String getSpeel() {
        return speel;
    }


    public void setSpeel(String speel) {
        this.speel = speel;
    }
    public Elf convertToElf(){
        //let's set speed of wizard with this formula
        int speed=speel.length()*5;
        return new Elf(getHealth(),getStrength(),getLives(),speed);
    }

    public String castRandomSpell(){
       if(spellLibrary==null){
           throw new IllegalStateException("SpellLibrary has not set");
       }
       return "Casting"+spellLibrary.getRandomSpell();
    }
}
