import com.ironhack.Elf;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ElfTest {

    Elf elf;

    @BeforeEach
    void setUp(){
        elf=new Elf(120,25,2,16);
    }

    @Test
    void returnElfSpeed(){
        assertEquals(16,elf.getSpeed());
    }

    @Test
    void checkElfLives(){
        elf.decrementLive();
        assertEquals(1,elf.getLives());
    }
}
