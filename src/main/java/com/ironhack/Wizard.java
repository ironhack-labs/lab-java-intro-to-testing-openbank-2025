package com.ironhack;

    public class Wizard extends Player {
        private String spell;
        private SpellLibrary spellLibrary;

        public Wizard(int health, int strength, int lives, String spell) {
            super(health, strength, lives);
            this.spell = spell;
        }

        public void setSpellLibrary(SpellLibrary spellLibrary){
            this.spellLibrary = spellLibrary;
        }
        public String castRandomSpell(){
            if (spellLibrary == null) {
                return "No spell!";
            }else {
                return "Casting" + spellLibrary.getRandomSpell();
            }
        }

        public Elf convertToElf() {
            return new Elf(this.getHealth(), this.getStrength(), this.getLives(), 20); // Default speed 20
        }

        // Getter and Setter
        public String getSpell() { return spell; }
        public void setSpell(String spell) { this.spell = spell; }
    }

