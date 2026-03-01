package org.example;

public class Warrior extends Player {
    private int force;
    public Warrior(int h, int s, int l, int f) { super(h, s, l); this.force = f; }

    public Elf convertToElf() {
        return new Elf(this.health, this.strength, this.lives, 10);
    }
}


