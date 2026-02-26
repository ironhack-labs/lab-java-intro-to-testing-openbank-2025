package com.ironhack.extension;

import java.util.Set;

public class SpecialKeyword {
    private static final Set<String> SPECIAL_KEYWORDS = Set.of(
            "abstract", "assert", "boolean", "break", "byte", "case", "catch", "char", "class",
            "const", "continue", "default", "do", "double", "else", "enum", "extends", "final", "finally", "float",
            "for", "goto", "if", "implements", "import", "instanceof", "int", "interface", "long", "native",
            "new", "package", "private", "protected", "public", "return", "sealed", "short", "static", "strictfp",
            "super", "switch", "synchronized", "this", "throw", "throws", "transient", "try", "var", "void",
            "volatile", "while", "non-sealed", "permits", "record", "yield"
    );

    public static boolean contains(String text) {
        for (String keyword : SPECIAL_KEYWORDS) {
            String regex = "\\b" + keyword + "\\b";
            if (text.matches(".*" + regex + ".*")) {
                return true;
            }
        }
        return false;
    }
}
