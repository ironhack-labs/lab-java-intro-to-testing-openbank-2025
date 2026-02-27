package com.ironhack;

public class OddNumbers {

    public static int[] getOddNumbers(int n) {
        if (n < 1) {
            return new int[0];
        }
        int count = (n + 1) / 2;
        int[] oddNumbers = new int[count];
        int index = 0;
        for (int i = 1; i <= n; i += 2) {
            oddNumbers[index++] = i;
        }
        return oddNumbers;

    }
}
