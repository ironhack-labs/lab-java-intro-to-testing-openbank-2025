import org.example.OddNumbers;
import org.junit.jupiter.api.Test;
import org.mockito.internal.matchers.ArrayEquals;

import java.sql.Array;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

public class OddNumbersTest {
    @Test
    public void shouldReturn_OddNumber_UpTo5(){
        assertArrayEquals(new int[] {1,3,5}, OddNumbers.getOddNumber(5));
    }

    @Test
    public void shouldReturn_OddNumbers_UpTo6(){
        assertArrayEquals(new int[] {1,3,5},OddNumbers.getOddNumber(6));
    }

    @Test
    public void shouldReturn_EmptyArray_WhenZero(){
        assertArrayEquals(new int[]{},OddNumbers.getOddNumber(0));
    }
    @Test
    public void shouldReturn_EmptyArray_WhenNegative(){
        assertArrayEquals(new int[]{},OddNumbers.getOddNumber(-5));
    }
    @Test
    public void shouldReturn_One_WhenInputIsOne(){
        assertArrayEquals(new int[]{1},OddNumbers.getOddNumber(1));
    }
}
