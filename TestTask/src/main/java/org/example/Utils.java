package org.example;

import java.util.Set;

/**
 * Utility class containing methods for mathematical operations and text parsing.
 * All methods follow clean code principles and check for edge cases.
 */
public class Utils {
    private static final Set<String> JAVA_KEYWORDS = Set.of(
            "abstract", "assert", "boolean", "break", "byte", "case", "catch", "char",
            "class", "const", "continue", "default", "do", "double", "else", "enum",
            "extends", "final", "finally", "float", "for", "goto", "if", "implements",
            "import", "instanceof", "int", "interface", "long", "native", "new",
            "package", "private", "protected", "public", "return", "short", "static",
            "strictfp", "super", "switch", "synchronized", "this", "throw", "throws",
            "transient", "try", "void", "volatile", "while"
    );

    /**
     * Returns an array of odd integers from 1 up to the given integer n.
     * * @param n The upper limit (inclusive).
     *
     * @return An array of odd integers. Returns an empty array if n < 1.
     */
    public int[] getOddIntegers(int n) {
        if (n < 1) {
            return new int[0];
        }

        int size = (n + 1) / 2;
        int[] odds = new int[size];

        int index = 0;

        for (int i = 1; i <= n; i += 2) {
            odds[index++] = i;
        }

        return odds;
    }

    /**
     * Checks if a given text contains any reserved Java keyword.
     * * @param text The string to be checked.
     *
     * @return true if it contains a keyword as an exact word, false otherwise.
     */
    public boolean containsJavaKeyword(String text) {
        if (text == null || text.trim().isEmpty()) {
            return false;
        }
        String[] words = text.split("\\W+");

        for (String word : words) {
            if (JAVA_KEYWORDS.contains(word)) {
                return true;
            }
        }
        return false;
    }
}
