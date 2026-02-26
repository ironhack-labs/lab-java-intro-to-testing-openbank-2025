import org.example.SpellLibrary;
import org.example.Wizard;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class WizardTest {

    @Mock
    private SpellLibrary spellLibrary;

    private Wizard wizard;

    @BeforeEach
    void setUp() {
        wizard = new Wizard(100, 20, 3, "Fire", spellLibrary);
    }

    @Test
    void testCastRandomSpell() {
        when(spellLibrary.getRandomSpell()).thenReturn("Ice ");

        String result = wizard.castRandomSpell();

        assertEquals("CastingIce ", result);
    }
}
