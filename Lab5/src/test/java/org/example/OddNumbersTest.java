package org.example;

import org.example.OddNumbers;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

public class OddNumbersTest {


    @Test
    void testShouldReturnOddsUpTo7() {
        int[] expected = {1, 3, 5, 7};
        assertArrayEquals(expected, OddNumbers.getOddsUpTo(7));
    }

    @Test
    void testShouldReturnOddsUpTo0(){
        int[] expected={};
        assertArrayEquals(expected, OddNumbers.getOddsUpTo(0));

    }



}
