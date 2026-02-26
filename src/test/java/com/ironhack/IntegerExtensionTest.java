package com.ironhack;

import com.ironhack.extension.IntegerExtension;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class IntegerExtensionTest {
    @Test
    void getOddsInInterval_returnsOdds() {
        List<Integer> odds = IntegerExtension.getOddsInInterval(10);

        assertEquals(List.of(1, 3, 5, 7, 9), odds);
    }

    @Test
    void getOddsInInterval_negative_n_throwsException() {
        assertThrows(IllegalArgumentException.class, () -> IntegerExtension.getOddsInInterval(-10));
    }

    @Test
    void getOddsInInterval_n_Zero_throwsException() {
        assertThrows(IllegalArgumentException.class, () -> IntegerExtension.getOddsInInterval(0));
    }
}