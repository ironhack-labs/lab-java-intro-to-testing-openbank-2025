package com.ironhack;

import java.sql.Array;
import java.util.ArrayList;

public class ArrayOfOddInts {
    public static int[] giveArrayOfOddInts(int n){
        int[] result;
        if(n <= 0){
            throw new IllegalArgumentException("Error: Only positive integers!");
        }
        if(n % 2 == 0){
            result = new int[n/2];
        }
        else {
            result = new int[n/2 + 1];
        }
        int x = 1;
        int i = 0;
        while(x <= n){
            result[i] = x;
            x += 2;
            i++;
        }
        return result;
    }

}
