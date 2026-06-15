package org.example;
import java.util.Scanner;

public class RemoveSpaces {
public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    System.out.println("enter sentence: ");
    String str=sc.nextLine();
    String result=str.replaceAll("\\s","");
    System.out.println(result);
}
}
