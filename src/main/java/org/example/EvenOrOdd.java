package org.example;
import java.util.Scanner;

public class EvenOrOdd {
    public static void com(){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter value: ");
        int val=sc.nextInt();
        if(val%2==0){
            System.out.println("this number is even number");
        }else{
            System.out.println("this is an odd number");
        }
    }
public static void main(String[]args){
com();
}
}
