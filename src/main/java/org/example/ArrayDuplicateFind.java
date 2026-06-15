package org.example;

public class ArrayDuplicateFind {
    public static void main(String[]args){
        int[]arr={21,23,354,11,21,11};

        for(int i=0;i< arr.length;i++){
            for(int j=0;j<arr.length;j++){
                if(arr[i]==arr[j]){
                    System.out.println(arr[i]);
                }
            }
        }
    }
}
