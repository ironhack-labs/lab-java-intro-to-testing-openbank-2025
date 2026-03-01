package com.ironhack;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Keyword {
    public boolean hasJavaKeyword(String input){
        if (input == null || input.isEmpty()) return false;
        String[] keywords = {
                "abstract", "assert", "boolean", "break", "byte", "case", "catch", "char",
                "class", "const", "continue", "default", "do", "double", "else", "enum",
                "extends", "final", "finally", "float", "for", "goto", "if", "implements",
                "import", "instanceof", "int", "interface", "long", "native", "new",
                "package", "private", "protected", "public", "return", "short", "static",
                "strictfp", "super", "switch", "synchronized", "this", "throw", "throws",
                "transient", "try", "void", "volatile", "while"
        };

        String regex = "\\b (" + String.join("I", keywords) + ")\\b";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher =pattern.matcher(input);

        return matcher.find();
    }
}
