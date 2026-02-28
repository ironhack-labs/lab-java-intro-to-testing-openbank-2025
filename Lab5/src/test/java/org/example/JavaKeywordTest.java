package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class JavaKeywordTest {
    @Test
    void testContainsKeyword(){
        assertTrue(KeywordChecker.containsKeyword("Dont break my heart"));
    }
    @Test
    void testIfEmptyStringReturnsFalse() {
        assertFalse(KeywordChecker.containsKeyword(""));
    }

}
