package com.ironhack.gametest;

import java.util.Set;

/**
 * Utility class that checks whether a given string contains any Java keyword.
 */
public class JavaKeywordChecker {

    // Official Java keywords (Java 21) – literals true/false/null are NOT keywords
    private static final Set<String> KEYWORDS = Set.of(
            "abstract", "assert", "boolean", "break", "byte", "case", "catch", "char",
            "class", "const", "continue", "default", "do", "double", "else", "enum",
            "extends", "final", "finally", "float", "for", "goto", "if", "implements",
            "import", "instanceof", "int", "interface", "long", "native", "new",
            "package", "private", "protected", "public", "return", "short", "static",
            "strictfp", "super", "switch", "synchronized", "this", "throw", "throws",
            "transient", "try", "var", "void", "volatile", "while"
    );

    /**
     * Checks if the input string contains any Java keyword as a whole word
     * (case-sensitive, surrounded by word boundaries).
     *
     * @param text text to check
     * @return true if any Java keyword is found, false otherwise
     */
    public static boolean containsJavaKeyword(String text) {
        if (text == null || text.isBlank()) {
            return false;
        }

        // Simple word boundary split – can be improved with regex if needed
        String[] words = text.split("\\W+");

        for (String word : words) {
            if (KEYWORDS.contains(word)) {
                return true;
            }
        }
        return false;
    }
}