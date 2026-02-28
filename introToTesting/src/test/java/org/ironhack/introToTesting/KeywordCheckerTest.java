package org.ironhack.introToTesting;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class KeywordCheckerTest {

    @Test
    void testContainsKeyword() {
        assertTrue(KeywordChecker.containsKeyword("Don't break my heart"));
    }

    @Test
    void testDoesNotContainKeyword() {
        assertFalse(KeywordChecker.containsKeyword("I love to breakdance"));
    }
}
