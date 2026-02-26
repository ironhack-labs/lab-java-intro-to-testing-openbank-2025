package com.ironhack;

import java.util.ArrayList;
import java.util.List;

public class OddNumberUtils {

    public static int[] getOddsUpTo(int n){

        int size = (n + 1) / 2;
        int[] result = new int[size];

        for (int i = 0; i < size; i++) {
            result[i] = 1 + i * 2;
        }
        return result;
    }
}
