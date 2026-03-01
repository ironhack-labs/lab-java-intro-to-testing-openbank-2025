package com.ironhack;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class KeywordTest {
    @Test
    public void keywordTest_True(){
        Keyword checker = new Keyword();
        boolean result = checker.hasJavaKeyword("The variable is a public int");

        System.out.println("Result was: " + result);

        assertTrue(result);
    }

    @Test
    public void keywordTest_False (){
        Keyword checker = new Keyword();
       boolean result = checker.hasJavaKeyword("I am interested in coding");
       System.out.print("Result was: " + result );
       assertFalse(result);
    }
    @Test
    public void KeywordTest_false_null() {
        Keyword checker = new Keyword();
        boolean result = checker.hasJavaKeyword( " ");
        System.out.print("Result was: " + result );
        assertFalse(result);
    }
}

