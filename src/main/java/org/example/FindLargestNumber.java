package org.example;

public class FindLargestNumber {
    public static void main(String[]args){
        int a,b,c;
        a=10;
        b=11;
        c=12;

        if(a>b && a>c){
            System.out.println("the largest number is a");
        }else if(b>c && b>a){
            System.out.println("the largest number is b");
        }else{
            System.out.println("the largest number is c");
        }
    }
}
