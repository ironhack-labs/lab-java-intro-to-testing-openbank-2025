package com.ironhack;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class WizardMockitoTest {

    @Mock
    private SpellLibrary spellLibrary;


    private  Wizard wizard;

    @BeforeEach
    void setUp() {
        wizard = new Wizard(100, 40, 10, 5, spellLibrary);
    }

    @Test
    void castSpell_returnsExpectedString() {
        // Arrange
        int spellPower = 50;
        wizard.setSpell(spellPower);
        String expectedSpell = "Fireball";
        when(spellLibrary.getRandomSpell()).thenReturn(expectedSpell);

        // Act
        String result = wizard.castSpell();

        // Assert
        assertEquals("Casting spell with power " + expectedSpell, result);

        verify(spellLibrary,times(1)).getRandomSpell();
    }


}
