import com.ironhack.SpellLibrary;
import com.ironhack.Wizard;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

public class WizardTest {

    @Test
    void castRandomSpellShouldCallSpellLibrary() {

        SpellLibrary mockLibrary = mock(SpellLibrary.class);

        when(mockLibrary.getRandomSpell()).thenReturn("Fireball");

        Wizard wizard = new Wizard(100,20,3,"Fire", mockLibrary);

        String result = wizard.castRandomSpell();

        assertEquals("Casting Fireball", result);

        verify(mockLibrary, times(1)).getRandomSpell();
    }
}
