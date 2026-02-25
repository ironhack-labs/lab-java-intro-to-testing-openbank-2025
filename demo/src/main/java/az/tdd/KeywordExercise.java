package az.tdd;

import java.util.ArrayList;
import java.util.Arrays;

public class KeywordExercise {

    
    public boolean check4Keywords(String sentence){

        boolean result = false;
        String[] words = sentence.split(" ");

        String[] fKeywords = new String[]{"break", "continue", "for", "new", "switch", "if", "do", "import", "else", "this", "throw"};
        ArrayList<String> keywords = new ArrayList<>(Arrays.asList(fKeywords));

        
        for (String string : words) {

            if(keywords.contains(string)){
                result = true;
            }
            else{result = false;}
        }

        return result;
    }


}
