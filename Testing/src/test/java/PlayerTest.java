
import static org.junit.jupiter.api.Assertions.*;

import com.ironhack.game.Elf;
import com.ironhack.game.Warrior;
import org.junit.jupiter.api.Test;

class PlayerTest {

    @Test
    void attack_reducesHealthByStrength() {
        Warrior attacker = new Warrior(100, 10, 3, 5);
        Elf target = new Elf(50, 2, 1, 7);

        attacker.attack(target);

        assertEquals(40, target.getHealth());
    }

    @Test
    void checkHealth_whenHealthZero_decrementLive_andRestoreHealth() {
        Warrior p = new Warrior(100, 10, 3, 5);
        p.setHealth(0);

        p.checkHealth();

        assertEquals(2, p.getLives());
        assertEquals(100, p.getHealth());
    }
}