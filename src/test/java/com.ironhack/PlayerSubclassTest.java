package com.ironhack;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PlayerSubclassTest {
    @Test
    public void testWarriorConversion() {
        Warrior warrior = new Warrior(100, 20, 3, 50);

        Elf elf = warrior.convertToElf();
        assertEquals(100, elf.getHealth());
        assertEquals(20, elf.getStrength());
        assertEquals(3, elf.getLives());
        assertEquals(10, elf.getSpeed());
        assertTrue(elf instanceof Elf);
    }

    @Test
    public void testWizardConversion() {
        Wizard wizard = new Wizard(80, 15, 2, "Fireball");


        Elf elf = wizard.convertToElf();

        assertEquals(80, elf.getHealth());
        assertEquals(2, elf.getLives());
        assertEquals(20, elf.getSpeed());
    }

    @Test
    public void testElfProperties() {
        Elf elf = new Elf(90, 10, 5, 100);
        assertEquals(100, elf.getSpeed());

        Warrior target = new Warrior(50, 10, 1, 10);
        elf.attack(target);

        assertEquals(40, target.getHealth());

    }


}