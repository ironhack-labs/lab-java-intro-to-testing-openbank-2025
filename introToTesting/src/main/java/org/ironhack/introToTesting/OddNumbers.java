package org.ironhack.introToTesting;

import java.util.ArrayList;

public class OddNumbers {

    public static int[] getOddNumbers(int n) {
        ArrayList<Integer> list = new ArrayList<>();

        for (int i = 1; i <= n; i++) {
            if (i % 2 != 0) {
                list.add(i);
            }
        }

        return list.stream().mapToInt(Integer::intValue).toArray();
    }
}
