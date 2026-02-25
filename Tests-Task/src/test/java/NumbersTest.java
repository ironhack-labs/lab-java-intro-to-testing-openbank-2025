import com.ironhack.Numbers;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class NumbersTest {

    @Test
    void shouldReturnOddNumbersUpToN() {
        int[] result = Numbers.getOddNumbers(7);
        assertArrayEquals(new int[]{1,3,5,7}, result);
    }

    @Test
    void shouldReturnEmptyArrayIfNIsLessThan1() {
        int[] result = Numbers.getOddNumbers(0);
        assertEquals(0, result.length);
    }

    @Test
    void shouldHandleEvenN() {
        int[] result = Numbers.getOddNumbers(6);
        assertArrayEquals(new int[]{1,3,5}, result);
    }
}