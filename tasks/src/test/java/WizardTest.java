import org.example.SpellLibrary;
import org.example.Wizard;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class WizardTest {
    @Test
    public void testCastRandomPlayer(){
        SpellLibrary mockLibrary = Mockito.mock(SpellLibrary.class);
        Mockito.when(mockLibrary.getRandomSpell()).thenReturn("Fireball");
        Wizard wizard = new Wizard(80, 15, 2, "Fireball", mockLibrary);
        String randomSpell = wizard.getRandomSpell();
        assertEquals("Casting Fireball", randomSpell);
        Mockito.verify(mockLibrary, Mockito.times(1)).getRandomSpell();
    }
}
