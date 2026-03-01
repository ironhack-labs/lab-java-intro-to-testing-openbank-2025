package org.example;

public class MyUtils {
    public static int[] getOddNumbers(int n) {
        int count = (n + 1) / 2;
        int[] result = new int[count];
        int index = 0;
        for (int i = 1; i <= n; i++) {
            if (i % 2 != 0) {
                result[index++] = i;
            }
        }
        return result;
    }
}
