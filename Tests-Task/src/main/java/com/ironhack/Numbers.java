package com.ironhack;

public class Numbers {
    public static int[] getOddNumbers(int n) {
        if (n < 1) return new int[0];

        int count = (n + 1) / 2;
        int[] result = new int[count];

        int index = 0;
        for (int i = 1; i <= n; i += 2) {
            result[index++] = i;
        }

        return result;
    }
}
