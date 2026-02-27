import org.example.JavaKeywords;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class JavaKeywordsTest {
    @Test
    void returnTrue_javaKeywordContains(){
        String text = "Don't break my heart";
        assertTrue(JavaKeywords.containsJavaKeyword(text));
    }

    @Test
    void returnFalse_javaKeywordContainsOnePart(){
        String text = "I love to breakdance";
        assertFalse(JavaKeywords.containsJavaKeyword(text));
    }
}
