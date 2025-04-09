import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class WarriorTest {

    Warrior warrior;

    @BeforeEach
    void setUp() {

        warrior = new Warrior(50, 20, 3, 100);
    }

    @Test
    @DisplayName("Test getForce method")
    void getForce() {

        assertEquals(100, warrior.getForce());
    }

    @Test
    @DisplayName("Test setForce method")
    void setForce() {

        warrior.setForce(150);
        assertEquals(150, warrior.getForce());
    }

    @Test
    @DisplayName("Test getHealth method")
    void getHealth() {

        assertEquals(50, warrior.getHealth());
    }

    @Test
    @DisplayName("Test setHealth method")
    void setHealth() {

        warrior.setHealth(10);
        assertEquals(10, warrior.getHealth());
    }

    @Test
    @DisplayName("Test getStrength method")
    void getStrength() {

        assertEquals(20, warrior.getStrength());
    }

    @Test
    @DisplayName("Test setStrength method")
    void setStrength() {

        warrior.setStrength(100);
        assertEquals(100, warrior.getStrength());
    }

    @Test
    @DisplayName("Test getLives method")
    void getLives() {

        assertEquals(3, warrior.getLives());
    }

    @Test
    @DisplayName("Test setLives method")
    void setLives() {

        warrior.setLives(15);
        assertEquals(15, warrior.getLives());
    }

    @Test
    @DisplayName("Test convertToElf method")
    void convertToElf() {

        Elf elf = warrior.convertToElf();
        assertNotNull(elf);
    }
}