import org.example.Elf;
import org.example.Warrior;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PlayerTest {
    @Test
    void testPlayerAttack_andHealthCheck() {

        Warrior attacker = new Warrior(100, 20, 3, 50);
        Elf target = new Elf(30, 10, 2, 15);
        attacker.attack(target);
        attacker.attack(target);
        assertEquals(1, target.getLives(), "Target should have lost 1 life");
        assertEquals(30, target.getHealth(), "Target health should be restored to original after losing a life");
    }
}
