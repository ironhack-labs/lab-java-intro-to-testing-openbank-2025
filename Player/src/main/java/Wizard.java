public class Wizard extends Player {

    private int spell;
    private final SpellLibrary spellLibrary;

    public Wizard(int health, int strength, int lives, int spell, SpellLibrary spellLibrary) {
        super(health, strength, lives);
        setSpell(spell);
        this.spellLibrary = spellLibrary;
    }


    public int getSpell() {
        return spell;
    }

    public void setSpell(int spell) {
        this.spell = spell;
    }

    public Elf convertToElf() {
        return new Elf(getHealth(), getStrength(), getLives(), getSpell());
    }

    public String castRandomSpell() {
        return "Casting " + spellLibrary.getRandomSpell();
    }


}
