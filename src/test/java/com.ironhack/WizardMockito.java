package com.ironhack;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

public class WizardMockito {
    @Test
    public void testCastRandomSpell(){
        SpellLibrary mockLibrary = Mockito.mock(SpellLibrary.class);
        when(mockLibrary.getRandomSpell()).thenReturn("Fireball");
        Wizard wizard = new Wizard(100, 20 , 3 , "magic misssle");
        wizard.setSpellLibrary(mockLibrary);

        String result = wizard.castRandomSpell();
        assertEquals("casting fireball" , result);

        verify(mockLibrary, times(1)).getRandomSpell();
    }
}
