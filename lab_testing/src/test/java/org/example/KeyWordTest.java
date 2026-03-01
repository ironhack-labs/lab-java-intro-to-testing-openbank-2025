package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class KeyWordTest{
    @Test
    public void testJavaKeywords() {
        assertTrue(KeywordChecker.hasKeyword("Don't break my heart"));
        assertFalse(KeywordChecker.hasKeyword("I love to breakdance"));
    }
}