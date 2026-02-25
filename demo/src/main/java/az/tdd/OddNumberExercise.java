package az.tdd;

public class OddNumberExercise {


    public int[] arrayOfOdds(int n) {

        if(n<=0){
            throw new IllegalArgumentException("illegal");
        }

        int length = n / 2 + 1;
        int arrIndex = 0;

        int[] array = new int[length];

        for (int i = 1; i <= n; i += 2) {

            array[arrIndex] = i;
            arrIndex++;

        }

        return array;
    }

}
