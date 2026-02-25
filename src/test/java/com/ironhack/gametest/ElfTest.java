package com.ironhack.gametest;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the Elf subclass.
 */
class ElfTest {

    private Elf elf;

    @BeforeEach
    void setUp() {
        elf = new Elf(90, 18, 3, 12);
    }

    @Test
    void constructor_shouldSetAllElfPropertiesCorrectly() {
        assertEquals(90, elf.getHealth());
        assertEquals(18, elf.getStrength());
        assertEquals(3, elf.getLives());
        assertEquals(12, elf.getSpeed(), "Speed should be initialized properly");
    }

    @Test
    void setSpeed_shouldAllowUpdatingSpeedValue() {
        elf.setSpeed(20);
        assertEquals(20, elf.getSpeed(), "Speed setter failed to update value");
    }

    @Test
    void speedProperty_shouldAcceptZeroAndNegativeValues() {
        elf.setSpeed(0);
        assertEquals(0, elf.getSpeed());

        elf.setSpeed(-3);
        assertEquals(-3, elf.getSpeed(), "Negative speed values should be allowed");
    }
}