package com.ironhack.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class WarriorTest {
    private Warrior warrior1;
    private Warrior warrior2;
    
    @BeforeEach
    void setUp() {
        warrior1 = new Warrior(
                200,
                40,
                5,
                30
        );
        warrior2 = new Warrior(
                200,
                30,
                5,
                20
        );
    }

    @Test
    void constructor_initializesCorrectly() {
        assertNotNull(warrior1);
        assertEquals(200, warrior1.getHealth());
        assertEquals(40, warrior1.getStrength());
        assertEquals(5, warrior1.getLives());
        assertEquals(30, warrior1.getForce());
    }

    @Test
    void attack_decreasesHealth() {
        warrior1.attack(warrior2);

        assertEquals(160, warrior2.getHealth());
    }

    @Test
    void attack_playerNull_throwsException() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> warrior1.attack(null));
        assertEquals("Player cannot be null", exception.getMessage());
    }

    @Test
    void checkHealth_healthZero_decreasesLives_healthIsOriginal() {
        warrior1.setHealth(0);
        warrior1.checkHealth();

        assertEquals(4, warrior1.getLives());
        assertEquals(200, warrior1.getHealth());
    }

    @Test
    void checkHealth_healthZero_1live_playerIsDead() {
        warrior1.setLives(1);
        warrior1.setHealth(0);
        warrior1.checkHealth();

        assertEquals(0, warrior1.getLives());
    }

    @Test
    void convertToElf_returnsElf() {
        Elf elf = warrior1.convertToElf();

        assertNotNull(elf);
        assertEquals(200, elf.getHealth());
        assertEquals(40, elf.getStrength());
        assertEquals(5, elf.getLives());
        assertEquals(0, elf.getSpeed());
    }
}