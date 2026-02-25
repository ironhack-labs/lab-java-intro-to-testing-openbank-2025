import com.ironhack.SpellLibrary;
import com.ironhack.Wizard;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class WizardTest {

    @Test
    void shouldCastFireball() {
        SpellLibrary mockLibrary = mock(SpellLibrary.class);

        when(mockLibrary.getRandomSpell()).thenReturn("Fireball");

        Wizard wizard = new Wizard(100, 20, 3, "Magic", mockLibrary);

        String result = wizard.castRandomSpell();

        verify(mockLibrary, times(1)).getRandomSpell();
        assertEquals("Casting Fireball", result);
    }
}