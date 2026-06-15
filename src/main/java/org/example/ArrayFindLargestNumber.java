package org.example;
import java.util.Scanner;
public class ArrayFindLargestNumber {
public static void main(String[]args){
    Scanner sc=new Scanner(System.in);
    int[]num=new int[5];
    for(int i=0;i<num.length;i++){
        System.out.println("enter number"+(i+1)+" : ");
        num[i]=sc.nextInt();
    }
    int largest=num[0];
    for(int i=0;i<num.length;i++){
        if(num[i]>largest){
            largest=num[i];
        }
    }
    System.out.println("largest number is "+largest);
}
}
