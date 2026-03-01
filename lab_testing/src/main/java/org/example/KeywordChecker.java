package org.example;

import java.util.*;

public class KeywordChecker {
    private static final Set<String> KEYWORDS = new HashSet<>(Arrays.asList(
            "abstract", "assert", "boolean", "break", "byte", "case", "catch", "char", "class", "const", "continue"
    ));

    public static boolean hasKeyword(String text) {
        String[] words = text.split("\\W+");
        for (String word : words) {
            if (KEYWORDS.contains(word)) return true;
        }
        return false;
    }
}
