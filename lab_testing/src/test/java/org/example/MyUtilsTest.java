package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

public class MyUtilsTest {
    @Test
    public void testOddNumbers(){
        int[] result={1,3,5,7,9};
        assertArrayEquals(result, MyUtils.getOddNumbers(9));
    }
}
