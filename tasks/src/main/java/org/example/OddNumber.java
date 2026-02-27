package org.example;

public class OddNumber {

//    public static  int[] getOddNums(int n ){
//        return new int[]{1,3,5,7,9};
//    }
    public static int[] getOddNums(int n){
        int size = (n+1)/2;
        int[] oddNumbers = new int[size];
        int i =1;
        int index = 0;
        while (i <= n){
            oddNumbers[index] = i;
            i += 2;
            index++;
        }
        return oddNumbers;
    }
}
