import org.example.Elf;
import org.example.Warrior;
import org.example.Wizard;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

public class PlayerTest {


    @Test
    public void warrior_ShouldDecrement_lifeAnd_Helth(){
        Warrior warrior=new Warrior(100, 20, 2, 50);
        warrior.setHealth(50);
        warrior.checkHealth();
        assertEquals(50,warrior.getHealth());
        assertEquals(2,warrior.getLives());

        warrior.setHealth(0);
        warrior.checkHealth();
        assertEquals(100,warrior.getHealth());
        assertEquals(1,warrior.getLives());
    }

    @Test
    public void warrior_ShouldDie_WhenLifeIs_Zero(){
        Warrior warrior=new Warrior(100, 20, 1, 50);

        warrior.setHealth(0);
        warrior.checkHealth();
        assertEquals(0,warrior.getLives());
        assertEquals(0,warrior.getHealth());
    }

    @Test
    public void attack_ShouldReduce_TargetHealth(){
        Warrior warrior=new Warrior(100, 20, 3, 50);
        Elf elf=new Elf(50,10,2,30);

        warrior.attack(elf);
        assertEquals(30,elf.getHealth());
        assertEquals(2,elf.getLives());

        warrior.attack(elf);
        warrior.attack(elf);
        assertEquals(50,elf.getHealth());
        assertEquals(1,elf.getLives());
    }

    @Test
    public void convertToElf_ShouldCopy_PropertiesFor_Warrior(){
        Warrior warrior=new Warrior(100, 20, 3, 50);

        Elf elf=warrior.convertToElf();
        assertEquals(100,elf.getHealth());
        assertEquals(20,elf.getStrength());
        assertEquals(3,elf.getLives());
        assertEquals(100,elf.getHealth());
        assertEquals(100,elf.getSpeed());
    }
    @Test
    public void convertToElf_ShouldCopy_PropertiesFor_Wizard(){
        Wizard wizard=new Wizard(100, 20, 3, "Fireball");

        Elf elf=wizard.convertToElf();
        assertEquals(100,elf.getHealth());
        assertEquals(20,elf.getStrength());
        assertEquals(3,elf.getLives());
        assertEquals(40,elf.getSpeed());
    }

    @Test
    public void attack_ShouldNotAffect_DeadPlayer(){
        Warrior warrior=new Warrior(100, 20, 3, 50);
        Elf elf=new Elf(50,10,0,30);

        warrior.attack(elf);
        assertEquals(50,elf.getHealth());
        assertEquals(0,elf.getLives());
    }
}
