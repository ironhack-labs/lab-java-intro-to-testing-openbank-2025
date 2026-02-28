package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;


public class WizardMockitoTest {
    @Test
    void TestCastRandomSpell(){
        SpellLibrary mockLibrary = mock(SpellLibrary.class);
        when(mockLibrary.getRandomSpell()).thenReturn("Fireball");
        Wizard wizard = new Wizard(100, 20, 3, "BasicSpel", mockLibrary);
        String result = wizard.castRandomSpell();
        verify(mockLibrary, times(1)).getRandomSpell();
        assertEquals("Casting Fireball", result);
    }
}
