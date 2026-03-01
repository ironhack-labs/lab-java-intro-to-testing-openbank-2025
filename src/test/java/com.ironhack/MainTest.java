package com.ironhack;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;

public class MainTest {

    @Test
    public void testGetOddsUpToFive() {
        Main program = new Main();
        int[] expected = {1, 3, 5};

        assertArrayEquals(expected, program.getOdds(5));
    }
}