package org.example;
import java.util.Scanner;

public class GetUserInput {

    public static void main(String[]args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter your name: ");
        String name=sc.nextLine();
        System.out.println("your Name Is: "+name);

        //nextline() =read full line
        //next()=read a line
        //nextInt()= read an integer
        //nextdouble()= read a decimal value


    }
}
