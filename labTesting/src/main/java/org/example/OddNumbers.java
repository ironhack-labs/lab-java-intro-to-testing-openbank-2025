package org.example;

public class OddNumbers {
    public static int[] getOddNumber(int n){

        if(n<1){
            return new int[0];
        }

        int[] result=new int[(n+1)/2];
        int index=0;
        for(int i=1;i<=n;i++){
            if(i%2!=0){
                result[index++]=i;
            }
        }
        return result;
    }
}
