import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import az.tdd.KeywordExercise;

public class KeywordExerciseTest {

    private KeywordExercise exercise;

    @BeforeEach
    void setup(){
        exercise = new KeywordExercise();
    }

    @Test
    void dontBreak(){
        assertEquals(true, exercise.check4Keywords("don't break"));
    }

    @Test
    void breakdown(){
        assertEquals(false, exercise.check4Keywords("yes breakdown"));
    }



}
