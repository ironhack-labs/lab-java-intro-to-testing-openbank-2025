import com.ironhack.Keywords;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class KeywordsTest {

    @Test
    void shouldReturnTrueIfContainsKeyword() {
        assertTrue(Keywords.containsJavaKeyword("Don't break my heart"));
    }

    @Test
    void shouldReturnFalseIfPartOfWord() {
        assertFalse(Keywords.containsJavaKeyword("I love to breakdance"));
    }

    @Test
    void shouldReturnFalseIfNoKeyword() {
        assertFalse(Keywords.containsJavaKeyword("Hello world"));
    }
}