package org.ironhack.introToTesting;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class OddNumbersTest {

    @Test
    void testOddNumbersUpTo10() {
        int[] result = OddNumbers.getOddNumbers(10);
        assertArrayEquals(new int[]{1,3,5,7,9}, result);
    }
}