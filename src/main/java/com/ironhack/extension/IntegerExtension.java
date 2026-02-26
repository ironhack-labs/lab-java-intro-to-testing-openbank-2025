package com.ironhack.extension;

import java.util.ArrayList;
import java.util.List;

public class IntegerExtension {
    public static List<Integer> getOddsInInterval(int n) {
        if (n <= 0) {
            throw new IllegalArgumentException("Specified n must be greater than zero");
        }
        List<Integer> odds = new ArrayList<>();
        for (int i = 1; i <= n; i += 2) {
            odds.add(i);
        }
        return odds;
    }
}
