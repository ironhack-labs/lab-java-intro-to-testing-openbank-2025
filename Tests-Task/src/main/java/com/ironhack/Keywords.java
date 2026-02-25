package com.ironhack;

import java.util.Set;
import java.util.regex.Pattern;

public class Keywords {

    private static final Set<String> JAVA_KEYWORDS = Set.of(
            "abstract","assert","boolean","break","byte","case","catch",
            "char","class","const","continue","default","do","double",
            "else","enum","extends","final","finally","float","for",
            "goto","if","implements","import","instanceof","int",
            "interface","long","native","new","package","private",
            "protected","public","return","short","static","strictfp",
            "super","switch","synchronized","this","throw","throws",
            "transient","try","void","volatile","while"
    );

    public static boolean containsJavaKeyword(String input) {
        for (String keyword : JAVA_KEYWORDS) {
            Pattern pattern = Pattern.compile("\\b" + keyword + "\\b");
            if (pattern.matcher(input).find()) {
                return true;
            }
        }
        return false;
    }
}
