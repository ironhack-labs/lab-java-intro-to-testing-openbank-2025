package org.example;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class KeywordChecker {
    private static final Set<String> Keywords=new HashSet<>(Arrays.asList("Break", "assert","boolean","break","byte","case","catch",
            "char","class","const","continue","default","do","double",
            "else","enum","extends","final","finally","float","for",
            "goto","if","implements","import","instanceof","int",
            "interface","long","native","new","package","private",
            "protected","public","return","short","static","strictfp",
            "super","switch","synchronized","this","throw","throws",
            "transient","try","void","volatile","while"));

    public static boolean containsKeyword(String text){
        if(text.isBlank() || text==null){
            return false;
        }

        String[] words= text.split(" ");
        for(String word : words){
            if(Keywords.contains(word)){
                return true;
            }
        }
        return false;

    }


}
