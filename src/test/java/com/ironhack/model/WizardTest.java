package com.ironhack.model;

import com.ironhack.library.SpellLibrary;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class WizardTest {
    private Wizard wizard1;
    private Wizard wizard2;

    @Mock
    private SpellLibrary spellLibrary;

    @BeforeEach
    void setUp() {
        wizard1 = new Wizard(
                200,
                40,
                5,
                "Spell",
                spellLibrary
        );
        wizard2 = new Wizard(
                200,
                30,
                5,
                "Spell",
                spellLibrary
        );
    }

    @Test
    void constructor_initializesCorrectly() {
        assertNotNull(wizard1);
        assertEquals(200, wizard1.getHealth());
        assertEquals(40, wizard1.getStrength());
        assertEquals(5, wizard1.getLives());
        assertEquals("Spell", wizard1.getSpell());
    }

    @Test
    void attack_decreasesHealth() {
        wizard1.attack(wizard2);

        assertEquals(160, wizard2.getHealth());
    }

    @Test
    void attack_playerNull_throwsException() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> wizard1.attack(null));
        assertEquals("Player cannot be null", exception.getMessage());
    }

    @Test
    void checkHealth_healthZero_decreasesLives_healthIsOriginal() {
        wizard1.setHealth(0);
        wizard1.checkHealth();

        assertEquals(4, wizard1.getLives());
        assertEquals(200, wizard1.getHealth());
    }

    @Test
    void checkHealth_healthZero_1live_playerIsDead() {
        wizard1.setLives(1);
        wizard1.setHealth(0);
        wizard1.checkHealth();

        assertEquals(0, wizard1.getLives());
    }

    @Test
    void convertToElf_returnsElf() {
        Elf elf = wizard1.convertToElf();

        assertNotNull(elf);
        assertEquals(200, elf.getHealth());
        assertEquals(40, elf.getStrength());
        assertEquals(5, elf.getLives());
        assertEquals(0, elf.getSpeed());
    }

    @Test
    void castRandomSpell_returnsUpdatedSpell() {
        when(spellLibrary.getRandomSpell()).thenReturn("Fireball");

        String result = wizard1.castRandomSpell();

        assertEquals("Casting Fireball", result);
        verify(spellLibrary, times(1)).getRandomSpell();
    }
}