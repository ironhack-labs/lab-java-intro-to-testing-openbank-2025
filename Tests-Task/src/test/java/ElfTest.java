import com.ironhack.Elf;
import com.ironhack.Warrior;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ElfTest {

    @Test
    void shouldInitializeElfCorrectly() {
        Elf elf = new Elf(80, 15, 2, 60);

        assertEquals(80, elf.getHealth());
        assertEquals(15, elf.getStrength());
        assertEquals(2, elf.getLives());
        assertEquals(60, elf.getSpeed());
    }

    @Test
    void shouldRestoreHealthAfterLosingLife() {
        Elf elf = new Elf(80, 15, 2, 60);
        Warrior attacker = new Warrior(100, 100, 3, 40);

        attacker.attack(elf);

        assertEquals(1, elf.getLives());
        assertEquals(80, elf.getHealth());
    }

    @Test
    void shouldDieWhenLivesReachZero() {
        Elf elf = new Elf(50, 10, 1, 40);
        Warrior attacker = new Warrior(100, 100, 3, 50);

        attacker.attack(elf);

        assertEquals(0, elf.getLives());
    }
}