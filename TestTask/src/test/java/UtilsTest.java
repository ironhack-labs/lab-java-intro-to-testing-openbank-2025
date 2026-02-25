import org.example.Utils;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class UtilsTest {
    private Utils utils;

    @BeforeEach
    void setUp() {
        utils = new Utils();
    }

    @Test
    void returnOddInteger(){
        int[] arr = utils.getOddIntegers(7);
        assertArrayEquals(new int[]{1,3,5,7}, arr);
    }

    @Test
    void testContainsJavaKeyword_ContainsKeyword() {
        String input = "Don't break my heart";
        assertTrue(utils.containsJavaKeyword(input));
    }

    @Test
    void testContainsJavaKeyword_ContainsKeywordAsSubstring() {
        String input = "I love to breakdance";
        assertFalse(utils.containsJavaKeyword(input));
    }
}
