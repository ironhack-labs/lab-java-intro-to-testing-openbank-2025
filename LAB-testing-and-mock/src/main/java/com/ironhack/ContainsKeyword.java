package com.ironhack;
import javax.lang.model.SourceVersion;

public class ContainsKeyword {
    public static boolean checkContainsKeyword(String input){
        boolean isFound = false;
        if(input.isEmpty() || input == null){
            throw new IllegalArgumentException("String cannot be empty or null");
        }
        else {
            String[] stringList = input.trim().split(" ");
            for(int i = 0; i < stringList.length; i++){
                if(SourceVersion.isKeyword(stringList[i])){
                    isFound = true;
                    break;
                }
            }
        }
        return isFound;
    }
}
