package org.example;
import java.util.Scanner;
public class ArraySearchElement {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter find element: ");
        int search=sc.nextInt();
        int[]arr={1,2,3,4,5};
        boolean found=false;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==search){
                found=true;
                System.out.println("element: "+arr[i]);
                break;
            }
        }
        if(!found){
            System.out.println("element is not found");

        }
    }
}
