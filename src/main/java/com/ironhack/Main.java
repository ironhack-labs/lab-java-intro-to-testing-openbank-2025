package com.ironhack;

public class Main {
    public int[] getOdds(int n) {
        if (n < 1) return new int[0];

        int count = 0;
        for (int i = 1; i <= n; i++) {
            if (i % 2 != 0) {
                count++;
            }
        }

        int[] result = new int[count];
        int index = 0;

        for (int i = 1; i <= n; i++) {
            if (i % 2 != 0) {
                result[index] = i;
                index++;
            }
        }
        return result;
    }
}