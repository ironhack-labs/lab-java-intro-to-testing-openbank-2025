package org.example;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PlayerTest {
    Warrior warrior;
    Wizard wizard;
    SpellLibrary dummyLibrary = () -> "Dummy";
    @BeforeEach
    void setUp(){
        warrior=new Warrior(20,10,50,5);
        wizard=new Wizard(30,30,30,"Fireball", dummyLibrary);
    }

    @Test
    public void testIfAttackReducesHealth(){
warrior.attack(wizard);
        assertEquals(20, wizard.getHealth());
    }
    @Test
    void testWarriorConvertToElf() {

        Elf elf = warrior.convertToElf();

        assertEquals(warrior.getHealth(), elf.getHealth());
        assertEquals(warrior.getStrength(), elf.getStrength());
        assertEquals(warrior.getLives(), elf.getLives());
    }
    @Test
    void testWizardConvertToElf() {

        Elf elf = wizard.convertToElf();

        assertEquals(wizard.getHealth(), elf.getHealth());

        assertEquals(wizard.getStrength(), elf.getStrength());


        assertEquals(wizard.getLives(), elf.getLives());
    }
}
