package com.ironhack;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

public class ArrayOfOddIntsTest {
    @Test
    void giveArrayOfOddInts_validValue_giveArray(){
        int[] shouldGive = {1, 3, 5 ,7 ,9};
        assertEquals(Arrays.toString(shouldGive), Arrays.toString(ArrayOfOddInts.giveArrayOfOddInts(9)));
    }

    @Test
    void giveArrayOfOddInts_zero_throwError(){
        assertThrows(IllegalArgumentException.class, () -> {
            ArrayOfOddInts.giveArrayOfOddInts(0);
        });
    }

    @Test
    void giveArrayOfOddInts_negative_error(){
        assertThrows(IllegalArgumentException.class, () -> {
            ArrayOfOddInts.giveArrayOfOddInts(-10);
        });
    }
}
