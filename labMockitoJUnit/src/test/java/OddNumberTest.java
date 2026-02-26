import com.ironhack.OddNumberUtils;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

public class OddNumberTest {
    @Test
    void shouldReturnOddNumbersFromOneToN() {
        int[] result = OddNumberUtils.getOddsUpTo(10);
        assertArrayEquals(new int[]{1, 3, 5, 7, 9}, result);
    }

    @Test
    void shouldReturnOnlyOneWhenNIsOne() {
        int[] result = OddNumberUtils.getOddsUpTo(1);
        assertArrayEquals(new int[]{1}, result);
    }
}
