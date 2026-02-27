package com.ironhack;

public class OddNumbers {

    public static int[] getOddNumbers(int n){
        int[] oddNumbers = new int[n];
        for (int i = 0; i < n; i++) {
            oddNumbers[i] = 2 * i + 1;
        }
        return oddNumbers;
    }

}
