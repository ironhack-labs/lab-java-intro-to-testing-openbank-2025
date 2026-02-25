package com.ironhack.gametest;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class WizardMockitoTest {

    @Mock
    private SpellLibrary spellLibrary;

    private Wizard wizard;  // ← sadə private sahə, @InjectMocks YOXDUR

    @BeforeEach
    void setUp() {
        // Wizard obyektini əl ilə yaradırıq və mock-u ötürürük
        wizard = new Wizard(100, 10, 3, "Fire", spellLibrary);
    }

    @Test
    void shouldCastRandomSpellAndReturnFormattedMessage() {
        // Arrange
        when(spellLibrary.getRandomSpell()).thenReturn("Thunderbolt");

        // Act
        String result = wizard.castRandomSpell();

        // Assert
        assertEquals("Casting Thunderbolt", result);

        // Verify
        verify(spellLibrary, times(1)).getRandomSpell();
    }

    @Test
    void shouldReturnCorrectMessageForDifferentSpell() {
        // Arrange
        when(spellLibrary.getRandomSpell()).thenReturn("Fireball");

        // Act
        String result = wizard.castRandomSpell();

        // Assert
        assertEquals("Casting Fireball", result);

        // Verify
        verify(spellLibrary, times(1)).getRandomSpell();
    }

    // Əlavə yoxlama testləri (istəsən silə bilərsən)
    @Test
    void shouldCallGetRandomSpellOnlyOnce() {
        when(spellLibrary.getRandomSpell()).thenReturn("Ice Shard");

        wizard.castRandomSpell();

        verify(spellLibrary, times(1)).getRandomSpell();
    }
}