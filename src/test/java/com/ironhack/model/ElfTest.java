package com.ironhack.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ElfTest {
    private Elf elf1;
    private Elf elf2;

    @BeforeEach
    public void setUp() {
        elf1 = new Elf(
                100,
                10,
                3,
                50
        );
        elf2 = new Elf(
                100,
                20,
                4,
                50
        );
    }

    @Test
    void constructor_initializesCorrectly() {
        assertNotNull(elf1);
        assertEquals(100, elf1.getHealth());
        assertEquals(10, elf1.getStrength());
        assertEquals(3, elf1.getLives());
        assertEquals(50, elf1.getSpeed());
    }

    @Test
    void attack_decreasesHealth() {
        elf1.attack(elf2);

        assertEquals(90, elf2.getHealth());
    }

    @Test
    void attack_playerNull_throwsException() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> elf1.attack(null));
        assertEquals("Player cannot be null", exception.getMessage());
    }

    @Test
    void checkHealth_healthZero_decreasesLives_healthIsOriginal() {
        elf1.setHealth(0);
        elf1.checkHealth();

        assertEquals(2, elf1.getLives());
        assertEquals(100, elf1.getHealth());
    }

    @Test
    void checkHealth_healthZero_1live_playerIsDead() {
        elf1.setLives(1);
        elf1.setHealth(0);
        elf1.checkHealth();

        assertEquals(0, elf1.getLives());
    }
}