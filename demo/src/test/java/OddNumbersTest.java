import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import az.tdd.OddNumberExercise;

public class OddNumbersTest {

    private OddNumberExercise oddNumber;

    @BeforeEach
    public void setup(){
        oddNumber = new OddNumberExercise();

    }

// metod --> 
    @Test //int[] qaytarir, exception atir amma
    void nIsIllegalValue(){
        assertThrows(IllegalArgumentException.class,
            () -> oddNumber.arrayOfOdds(-5));

    }


    @Test
    void nIsAcceptable(){
        assertArrayEquals(new int[]{1, 3, 5}, oddNumber.arrayOfOdds(5));
    }


}
