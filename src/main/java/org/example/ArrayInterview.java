package org.example;

public class ArrayInterview {
    public static void main(String[]args)
    {
        //print array index and value
        int[]arr1={1,2,3,4,5};
        for(int i=0;i<arr1.length;i++){
            System.out.println("index: "+i+ "value: "+arr1[i]);
        }

        System.out.println(arr1[1]);

        arr1[2]=99;

        System.out.println(arr1[2]);
    }
}
