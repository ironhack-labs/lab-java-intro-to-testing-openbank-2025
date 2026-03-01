
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import com.ironhack.game.Elf;
import com.ironhack.game.SpellLibrary;
import com.ironhack.game.Wizard;
import org.junit.jupiter.api.Test;

class WizardTest {

    @Test
    void convertToElf_returnsElfWithSameBaseValues() {
        SpellLibrary lib = mock(SpellLibrary.class);
        Wizard w = new Wizard(90, 7, 2, "Ice", lib);

        Elf e = w.convertToElf();

        assertEquals(90, e.getHealth());
        assertEquals(7, e.getStrength());
        assertEquals(2, e.getLives());
        assertEquals(0, e.getSpeed());
    }

    @Test
    void castRandomSpell_mockitoTest() {
        SpellLibrary lib = mock(SpellLibrary.class);
        when(lib.getRandomSpell()).thenReturn("Fireball");

        Wizard w = new Wizard(100, 10, 2, "any", lib);

        String result = w.castRandomSpell();

        verify(lib, times(1)).getRandomSpell();
        assertEquals("Casting Fireball", result);
    }
}