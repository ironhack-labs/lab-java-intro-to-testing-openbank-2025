package com.ironhack;

import com.ironhack.extension.SpecialKeyword;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SpecialKeywordTest {

    @Test
    void contains_returnsTrue() {
        assertTrue(SpecialKeyword.contains("abstract"));
    }

    @Test
    void contains_wordModified_returnsFalse() {
        assertFalse(SpecialKeyword.contains("abstraction"));
        assertFalse(SpecialKeyword.contains("Abstract"));
    }

    @Test
    void contains_inside_sentence_returnsTrue() {
        assertTrue(SpecialKeyword.contains("I like abstract details"));
    }

    @Test
    void contains_punctuation_returnsTrue() {
        assertTrue(SpecialKeyword.contains("I will continue, soon"));
    }
}
