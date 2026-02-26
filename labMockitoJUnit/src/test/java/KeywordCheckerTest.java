import com.ironhack.KeywordChecker;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class KeywordCheckerTest {
        @Test
        void shouldDetectJavaKeyword() {
            assertTrue(KeywordChecker.containsKeyword("Don't break my heart"));
        }

        @Test
        void shouldDetectMultipleKeywords() {
            assertTrue(KeywordChecker.containsKeyword("if for while"));
        }
}

