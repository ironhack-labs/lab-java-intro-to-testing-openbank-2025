package com.ironhack;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class JavaKeywordsTest {


    @Test
    void returnsTrueWhenKeywordInSentence(){
        assertTrue(JavaKeywords.isJavaKeyword("Dont break my heart"));
    }

    @Test
    void returnsFalseWhenKeywordInWord(){
        assertFalse(JavaKeywords.isJavaKeyword("I love to breakdance"));
    }

    @Test
    void returnFalseWhenNoKeywordInSentence(){
        assertFalse(JavaKeywords.isJavaKeyword("I love to dance"));
    }

}