import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class TDDTest {

    @Test
    @DisplayName("Test getOddNumbers method")
    void getOddNumbers() {
        int[] expected = {1, 3, 5};

        assertArrayEquals(expected, TDD.getOddNumbers(6));
    }

    @Test
    @DisplayName("Test getOddNumbers method")
    void getOddNumbersEmpty() {
        int[] expected = {};

        assertArrayEquals(expected, TDD.getOddNumbers(0));
    }

    @Test
    @DisplayName("Test checkJavaKeywords method")
    void checkJavaKeywords() {
        String string = "Hello World I break the short circuit";
        assertTrue(TDD.checkJavaKeywords(string));
    }

    @Test
    @DisplayName("Test checkNotJavaKeywords method")
    void checkNotJavaKeywords() {
        String string = "Hello World I am a Java developer";
        assertFalse(TDD.checkJavaKeywords(string));
    }
}