package org.example;
import java.util.Scanner;
public class FindPrimeNumber {

    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter number: ");
        int num=sc.nextInt();
        boolean isprime=true;
        if(num<=1){
            isprime=false;
        }else{
            for(int i=2;i<num;i++){
                if(num%i==0){
                    isprime=false;
                    break;
                }

                }
            }
        if(isprime){
            System.out.println("that number is prime number");
        }else{
            System.out.println("this is not prime number");
        }
    }
}
