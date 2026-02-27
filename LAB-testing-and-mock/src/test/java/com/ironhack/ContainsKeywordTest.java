package com.ironhack;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ContainsKeywordTest {
    private String input;

    @Test
    void checkContainsKeyword_emptyValue_error(){
        assertThrows(IllegalArgumentException.class, () -> {
            ContainsKeyword.checkContainsKeyword("");
        });
    }

    @Test
    void checkContainsKeyword_containingString_true(){
        assertTrue(ContainsKeyword.checkContainsKeyword("Don't break my heart"));
    }

    @Test
    void checkContainsKeyword_notContainingString_false(){
        assertFalse(ContainsKeyword.checkContainsKeyword("I love to breakdance"));
    }
}
