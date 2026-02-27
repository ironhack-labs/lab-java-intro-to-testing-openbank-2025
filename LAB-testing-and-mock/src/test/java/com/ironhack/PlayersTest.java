package com.ironhack;
import com.ironhack.Wizard;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.exceptions.base.MockitoException;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class PlayersTest {
    @Mock
    private SpellLibrary spellLibrary;

    private Warrior warrior = new Warrior(100, 20, 3);

    @InjectMocks
    private Wizard wizard = new Wizard(70, 35, 2);

    @Test
    void decrementLive_loseAlife_minusOne(){
        wizard.decrementLive();
        assertEquals(1, wizard.getLives());
    }

    @Test
    void attack_decreaseEnenmyLife_correctly(){
        wizard.attack(warrior);
        assertEquals(65 ,warrior.getHealth());
    }

    @Test
    void checkHealth_decrementLive_minusOnes(){
        warrior.setHealth(-12);
        warrior.decrementLive();
        assertEquals(2, warrior.getLives());
    }

    @Test
    void convertToElf_warrior_toElf(){
        assertEquals("class com.ironhack.Elf", warrior.convertToElf().getClass().toString());
    }

    @Test
    void getRandomSpell_gettingSpell_Works(){
        when(spellLibrary.getRandomSpell()).thenReturn("Fireball");
        assertEquals("Fireball", spellLibrary.getRandomSpell());
        verify(spellLibrary, times(1)).getRandomSpell();
    }
}
