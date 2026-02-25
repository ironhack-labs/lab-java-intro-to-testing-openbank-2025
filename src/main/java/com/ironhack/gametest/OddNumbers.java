package com.ironhack.gametest;

import java.util.ArrayList;
import java.util.List;

/**
 * Utility class for generating odd numbers.
 */
public class OddNumbers {

    /**
     * Returns an array of all odd integers from 1 to n (inclusive) if n >= 1.
     * Returns empty array if n < 1.
     *
     * @param n upper bound (inclusive)
     * @return array of odd numbers
     */
    public static int[] getOddNumbersUpTo(int n) {
        if (n < 1) {
            return new int[0];
        }

        List<Integer> odds = new ArrayList<>();
        for (int i = 1; i <= n; i += 2) {
            odds.add(i);
        }

        return odds.stream().mapToInt(i -> i).toArray();
    }
}