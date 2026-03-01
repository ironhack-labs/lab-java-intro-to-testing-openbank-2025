

import static org.junit.jupiter.api.Assertions.*;

import com.ironhack.game.Elf;
import com.ironhack.game.Warrior;
import org.junit.jupiter.api.Test;

class WarriorTest {

    @Test
    void convertToElf_returnsElfWithSameBaseValues() {
        Warrior w = new Warrior(80, 9, 2, 55);

        Elf e = w.convertToElf();

        assertEquals(80, e.getHealth());
        assertEquals(9, e.getStrength());
        assertEquals(2, e.getLives());
        assertEquals(55, e.getSpeed());
    }
}