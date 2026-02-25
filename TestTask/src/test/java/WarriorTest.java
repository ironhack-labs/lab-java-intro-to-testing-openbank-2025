import org.example.Elf;
import org.example.Warrior;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class WarriorTest {
    @Test
    void testWarriorConvertToElf() {
        Warrior warrior = new Warrior(100, 30, 3, 50);
        Elf convertedElf = warrior.convertToElf();

        assertNotNull(convertedElf);
        assertEquals(100, convertedElf.getHealth());
        assertEquals(30, convertedElf.getStrength());
        assertEquals(3, convertedElf.getLives());

    }
}
