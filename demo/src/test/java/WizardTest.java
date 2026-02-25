
//during writing this classs i used ai, because im learning 
// testing, and i can't do this all by myself



import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import az.tdd.SpellLibrary;
import az.tdd.Wizard;

@ExtendWith(MockitoExtension.class)
public class WizardTest {


@Mock
private SpellLibrary spellLibrary;

@InjectMocks
private Wizard wizard;

@Test
void getRandomSpellTest(){

    when(spellLibrary.getRandomSpell()).thenReturn("Fireball");

    String result = wizard.castRandomSpell();

    //idk why we're doing this, but okay nevermind
    verify(spellLibrary, times(1)).getRandomSpell();
    assertEquals("Casting Fireball", result);
}





}
