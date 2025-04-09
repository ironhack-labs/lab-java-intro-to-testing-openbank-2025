import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class WizardTest {

    Wizard wizard;

    @BeforeEach
    void setUp() {

        wizard = new Wizard(50, 20, 3, 100);
    }

    @Test
    @DisplayName("Test getSpell method")
    void getSpell() {

        assertEquals(100, wizard.getSpell());
    }

    @Test
    @DisplayName("Test setSpell method")
    void setSpell() {

        wizard.setSpell(150);
        assertEquals(150, wizard.getSpell());
    }

    @Test
    @DisplayName("Test getHealth method")
    void getHealth() {

        assertEquals(50, wizard.getHealth());
    }

    @Test
    @DisplayName("Test setHealth method")
    void setHealth() {

        wizard.setHealth(150);
        assertEquals(150, wizard.getHealth());
    }

    @Test
    @DisplayName("Test getStrength method")
    void getStrength() {

        assertEquals(20, wizard.getStrength());
    }

    @Test
    @DisplayName("Test setStrength method")
    void setStrength() {

        wizard.setStrength(50);
        assertEquals(50, wizard.getStrength());
    }

    @Test
    @DisplayName("Test getLives method")
    void getLives() {

        assertEquals(3, wizard.getLives());
    }

    @Test
    @DisplayName("Test setLives method")
    void setLives() {

        wizard.setLives(15);
        assertEquals(15, wizard.getLives());
    }

    @Test
    @DisplayName("Test convertToElf method")
    void convertToElf() {

        Elf elf = wizard.convertToElf();
        assertNotNull(elf);
    }
}