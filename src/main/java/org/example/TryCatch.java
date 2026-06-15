package org.example;
import java.util.Scanner;
public class TryCatch {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
       try{
           System.out.println("enter first number :");
           int number=sc.nextInt();

           System.out.println("enter second number: ");
           int number2=sc.nextInt();

           int result=number/number2;
           System.out.println(result);
       }catch(ArithmeticException e){
           System.out.println("cannot devide by zero" +e);

        }
    }
}
