package org.example;
import java.util.Scanner;
public class SwapNumber {
    public static void main(String[]args){
        int a=10;
        int b=90;

        int temp=a; //a wala value eka thawakalikawa variable ekaka store karanawa (temp=90)
        a=b; //methanadi a wala value eka change wenwa a=90 b=90
        b=temp; //methanadi b walata a wala value eka assign karanwa

        System.out.println("a= "+a +" "+"b= "+ b);


    }
}
