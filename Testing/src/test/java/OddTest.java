
import static org.junit.jupiter.api.Assertions.*;

import com.ironhack.Odd;
import org.junit.jupiter.api.Test;

class OddTest {

    @Test
    void testOddsUpTo7() {
        assertArrayEquals(new int[]{1,3,5,7}, Odd.oddsUpTo(7));
    }

    @Test
    void testOddsUpTo0() {
        assertArrayEquals(new int[]{}, Odd.oddsUpTo(0));
    }
}