
import static org.junit.jupiter.api.Assertions.*;

import com.ironhack.JavaKeywordChecker;
import org.junit.jupiter.api.Test;

class JavaKeywordCheckerTest {

    @Test
    void breakAsWord_true() {
        assertTrue(JavaKeywordChecker.hasJavaKeyword("Don't break my heart"));
    }

    @Test
    void breakdance_false() {
        assertFalse(JavaKeywordChecker.hasJavaKeyword("I love to breakdance"));
    }
}