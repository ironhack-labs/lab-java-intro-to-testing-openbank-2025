package org.example;

public class OddNumbers {
    public static  int[] getOddsUpTo(int n){
        if(n<1){
            return new int[0];
        }
        int count=(n+1)/2;
        int[] newArr=new int[count];
        int index=0;
        for(int i=1; i<n; i+=2){
            newArr[index]=i;
        }
        return newArr;
    }
}
