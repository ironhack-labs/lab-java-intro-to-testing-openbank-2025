import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class ElfTest {

    Elf elf;

    @BeforeEach
    void setUp() {

        elf = new Elf(50, 20, 3, 100);
    }

    @Test
    @DisplayName("Test getSpeed method")
    void getSpell() {

        assertEquals(100, elf.getSpeed());
    }

    @Test
    @DisplayName("Test setSpeed method")
    void setSpell() {

        elf.setSpeed(150);
        assertEquals(150, elf.getSpeed());
    }

    @Test
    @DisplayName("Test getHealth method")
    void getHealth() {

        assertEquals(50, elf.getHealth());
    }

    @Test
    @DisplayName("Test setHealth method")
    void setHealth() {

        elf.setHealth(150);
        assertEquals(150, elf.getHealth());
    }

    @Test
    @DisplayName("Test getStrength method")
    void getStrength() {

        assertEquals(20, elf.getStrength());
    }

    @Test
    @DisplayName("Test setStrength method")
    void setStrength() {

        elf.setStrength(50);
        assertEquals(50, elf.getStrength());
    }

    @Test
    @DisplayName("Test getLives method")
    void getLives() {

        assertEquals(3, elf.getLives());
    }

    @Test
    @DisplayName("Test setLives method")
    void setLives() {

        elf.setLives(15);
        assertEquals(15, elf.getLives());
    }


}