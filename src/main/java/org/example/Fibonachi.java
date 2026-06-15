package org.example;
import java.util.Scanner;
public class Fibonachi {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter terms: ");
        int n=sc.nextInt();

        int first=0;
        int second=1;

        for(int i=0;i<=n;i++){
            System.out.println(first+" ");
            int next=first+second;
            first=second;
            second=next;

        }



    }
}
