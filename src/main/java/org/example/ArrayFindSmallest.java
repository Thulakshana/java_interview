package org.example;
import java.util.Scanner;
public class ArrayFindSmallest {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int[]num=new int[5];
        for(int i=0;i<num.length;i++){
            System.out.println("enter number "+(i+1)+": ");
            num[i]=sc.nextInt();
        }
        int small=num[0];
        for(int i=0;i<num.length;i++){
            if(num[i]<small){
                small=num[i];
            }
        }
        System.out.println("smallest is "+small);


    }
}
