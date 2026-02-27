package com.ironhack;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class WizardTest {
    private  Wizard wizard;
    private SpellLibrary spellLibrary;

    @BeforeEach
    void setUp() {


        wizard = new Wizard(100, 40, 10, 5, spellLibrary);
    }

    @Test
    void testDecrementLivePoints() {
        //take damage to decrease health  then decrement lives and check if health is reset to 100
        wizard.setHealth(19);
        wizard.decremenetLives();
        assertEquals(9, wizard.getLives());
        assertEquals(100, wizard.getHealth());
    }

    @Test
    void decrementLive_printMessage_underZeroLives() {
        wizard.setHealth(19);
        wizard.setLives(1);

        wizard.decremenetLives();
        assertEquals(0, wizard.getLives());
        assertEquals(19, wizard.getHealth());
    }

    @Test
    void attackToPlayer() {
        Player player = new Warrior(100, 50, 10, 5);
        wizard.attack(player);
        assertEquals(60, player.getHealth());

    }

    @Test
    void checkHealth_decrementLives_underZeroHealth() {
        // Set health to 0 and check if lives are decremented and health is reset to 100
        wizard.setHealth(0);
        wizard.checkHealth();
        assertEquals(9, wizard.getLives());

        assertEquals(100, wizard.getHealth());
    }

    @Test
    void checkHealth_doNotDecrementLives_aboveZeroHealth() {
        // Set health to a positive value and check that lives are not decremented
        wizard.setHealth(50);
        wizard.checkHealth();
        assertEquals(10, wizard.getLives());
        assertEquals(50, wizard.getHealth());
    }

    @Test
    void convertToElf() {
        Elf elf = wizard.convertToElf();
        assertEquals(wizard.getHealth(), elf.getHealth());
        assertEquals(wizard.getStrength(), elf.getStrength());
        assertEquals(wizard.getLives(), elf.getLives());
        assertEquals(11, elf.getSpeed());
    }

}