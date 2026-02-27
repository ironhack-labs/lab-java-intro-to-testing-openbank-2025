import org.example.Elf;
import org.example.Warrior;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PlayerTest {

    private Warrior warrior;
    private Elf elf;

    @BeforeEach
    public void setup() {
        warrior = new Warrior(100 , 30,3,5);
        elf = new Elf(80, 20 ,5,10);
    }

    @Test
    public void testAttack(){
        warrior.attack(elf);
        assertEquals(50,elf.getHealth());
    }

    @Test
    public void testCheckHealth(){

        warrior.setHealth(0);
        warrior.checkHealth();
        assertEquals(2,warrior.getLives());
        assertEquals(100,warrior.getHealth());
    }
    @Test
    public void testConvertToElfFromWarrior(){
        Elf elf2 =warrior.convertToElf();
        assertEquals(100, elf2.getHealth());
        assertEquals(30, elf2.getStrength());
        assertEquals(3, elf2.getLives());
        assertEquals(10, elf2.getSpeed());
    }
}
