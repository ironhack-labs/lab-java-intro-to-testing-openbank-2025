import org.example.OddNumber;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class OddNumberTest {
    @Test
    public void allOddNumbers_upTo10(){
        int n = 10;
        int[] oddNumbers = {1,3,5,7,9};
        assertArrayEquals(oddNumbers, OddNumber.getOddNums(n));
    }
    @Test
    public void emptyArrayForZero(){
        int n = 0;
        int[] oddNumbers = {};
        assertArrayEquals(oddNumbers, OddNumber.getOddNums(n));
    }

}
