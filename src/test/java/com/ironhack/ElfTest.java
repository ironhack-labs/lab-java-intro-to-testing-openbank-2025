package com.ironhack;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ElfTest {
    private Elf elf;
    @BeforeEach
    void setUp() {
        elf = new Elf(100, 55, 10, 5);
    }

    @Test
    void testDecrementLivePoints() {
        //take damage to decrease health  then decrement lives and check if health is reset to 100
        elf.setHealth(19);
        elf.decremenetLives();
        assertEquals(9, elf.getLives());
        assertEquals(100, elf.getHealth());
    }

    @Test
    void decrementLive_printMessage_underZeroLives() {
        elf.setHealth(19);
        elf.setLives(1);

        elf.decremenetLives();
        assertEquals(0, elf.getLives());
        assertEquals(19, elf.getHealth());
    }

    @Test
    void attackToPlayer() {
        Player player = new Warrior(100, 50, 10, 5);
        elf.attack(player);
        assertEquals(45, player.getHealth());
    }

    @Test
    void checkHealth_decrementLives_underZeroHealth() {
        // Set health to 0 and check if lives are decremented and health is reset to 100
        elf.setHealth(0);
        elf.checkHealth();
        assertEquals(9, elf.getLives());

        assertEquals(100, elf.getHealth());

    }

    @Test
    void checkHealth_doNotDecrementLives_aboveZeroHealth() {
        // Set health to a positive value and check that lives are not decremented
        elf.setHealth(50);
        elf.checkHealth();
        assertEquals(10, elf.getLives());
        assertEquals(50, elf.getHealth());
    }

}