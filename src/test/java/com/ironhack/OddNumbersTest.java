package com.ironhack;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class OddNumbersTest {

    @Test
    void returnsOddNumbersUptoN(){
        int[] result = OddNumbers.getOddNumbers(10);
        int[] expected = {1,3,5,7,9};
        assertArrayEquals(expected, result);
    }

    @Test
    void returnsEmptyArrayForZero(){
        int[] result = OddNumbers.getOddNumbers(0);
        int[] expected = {};
        assertArrayEquals(expected, result);
    }


}