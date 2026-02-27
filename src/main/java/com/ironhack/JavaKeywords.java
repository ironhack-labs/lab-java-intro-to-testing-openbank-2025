package com.ironhack;

import java.util.Set;

public class JavaKeywords {
private static final Set<String> JAVA_KEYWORDS=Set.of(
        "abstract","assert","boolean","break","byte","case","catch","char","class",
        "const","continue","default","do","double","else","enum","extends","final",
        "finally","float","for","goto","if","implements","import","instanceof",
        "int","interface","long","native","new","package","private","protected",
        "public","return","short","static","strictfp","super","switch","synchronized",
        "this","throw","throws","transient","try","void","volatile","while");

public  static boolean isJavaKeyword(String word) {
    if (word == null || word.isEmpty()) {
        return false;
    }
    String[] words = word.toString().split("\\W+");
    for (String w : words) {
        if (JAVA_KEYWORDS.contains(w)) {
            return true;
        }
    }
    return false;
}


}
