import org.example.JavaKeywordChecker;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class JavaKeywordCheckerTest {
    @Test
    public void shouldReturn_True_WhenStringContainsKeyword(){
        assertTrue(JavaKeywordChecker.containsJavaKeyword("Dont't break my heart"));
    }
    @Test
    public void shouldReturn_False_WhenStringPartOfWord(){
        assertFalse(JavaKeywordChecker.containsJavaKeyword("I love to breakdance"));
    }
    @Test
    public void shouldReturn_True_WhenStringContainsMultipleKeywords(){
        assertTrue(JavaKeywordChecker.containsJavaKeyword("public static void main"));
    }
    @Test
    public void shouldReturn_False_WhenNoKeywordExists(){
        assertFalse(JavaKeywordChecker.containsJavaKeyword("Hello world!"));
    }
    @Test
    public void shouldBe_CaseSensitive(){
        assertFalse(JavaKeywordChecker.containsJavaKeyword("Break the rules"));
    }
}
