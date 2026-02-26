package com.ironhack;

public class KeywordChecker {
    private static final String[] JAVA_KEYWORDS = {
            "abstract","assert","boolean","break","byte","case","catch","char",
            "class","const","continue","default","do","double","else","enum",
            "extends","final","finally","float","for","goto","if","implements",
            "import","instanceof","int","interface","long","native","new",
            "package","private","protected","public","return","short","static",
            "strictfp","super","switch","synchronized","this","throw","throws",
            "transient","try","void","volatile","while"
    };

    public static boolean containsKeyword(String input) {
        String[] words = input.split(" ");
        for (String word : words) {
            for (String keyword : JAVA_KEYWORDS) {
                if (word.equals(keyword)) {
                    return true;
                }
            }
        }
        return false;
    }
}
