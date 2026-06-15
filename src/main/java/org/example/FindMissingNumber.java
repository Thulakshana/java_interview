package org.example;

public class FindMissingNumber {
    public static void main(String[] args){
        int[]arr={1,2,3,5};
        int n=5;
        int expectedsum=n*(n=1)/2;

        int actualsum=0;

        for(int i=0;i<arr.length;i++){
            actualsum=actualsum+arr[i];
        }
        int missing=expectedsum-actualsum;

        System.out.println(missing);

    }
}
