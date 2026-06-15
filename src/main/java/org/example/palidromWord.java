package org.example;
import java.util.Scanner;
public class palidromWord {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter word: ");
        String str=sc.nextLine();
        String reverse="";
        for(int i=str.length()-1;i>=0;i--){
            reverse=reverse+str.charAt(i);
        }
        if(str.equals(reverse)){
            System.out.println("palidrome");
        }else{
            System.out.println("not palidrom");
        }
    }
}
