package org.example;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class WizardTest {

    @Test
    public void testCastRandomSpellWithMockito() {
        SpellLibrary mockLib = mock(SpellLibrary.class);

        when(mockLib.getRandomSpell()).thenReturn("Fireball");

        Wizard wizard = new Wizard(100, 20, 3, "Magic", mockLib);

        String result = wizard.castRandomSpell();

        assertEquals("Casting Fireball", result);

        verify(mockLib, times(1)).getRandomSpell();
    }
}