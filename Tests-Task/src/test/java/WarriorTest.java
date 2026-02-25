import com.ironhack.Elf;
import com.ironhack.Warrior;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class WarriorTest {

    @Test
    void shouldInitializeWarriorCorrectly() {
        Warrior warrior = new Warrior(100, 20, 3, 50);

        assertEquals(100, warrior.getHealth());
        assertEquals(20, warrior.getStrength());
        assertEquals(3, warrior.getLives());
        assertEquals(50, warrior.getForce());
    }

    @Test
    void shouldConvertWarriorToElf() {
        Warrior warrior = new Warrior(100, 20, 3, 50);

        Elf elf = warrior.convertToElf();

        assertNotNull(elf);
        assertEquals(100, elf.getHealth());
        assertEquals(20, elf.getStrength());
        assertEquals(3, elf.getLives());
    }

    @Test
    void shouldAttackAnotherPlayer() {
        Warrior attacker = new Warrior(100, 30, 3, 50);
        Elf defender = new Elf(100, 10, 3, 40);

        attacker.attack(defender);

        assertEquals(70, defender.getHealth());
    }

    @Test
    void shouldDecreaseLifeWhenHealthReachesZero() {
        Warrior attacker = new Warrior(100, 150, 3, 50);
        Elf defender = new Elf(100, 10, 3, 40);

        attacker.attack(defender);

        assertEquals(2, defender.getLives());
        assertEquals(100, defender.getHealth()); // restored to original health
    }
}