package org.example;
import java.util.ArrayList;
import java.util.Scanner;
public class InputArrayList {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        ArrayList<String> list=new ArrayList<>();
        for(int i=0;i<4;i++){
            System.out.println("enter name: ");
            list.add(sc.nextLine());
        }

        for(int j=0;j<list.size();j++){
            System.out.println(list.get(j));
        }
        System.out.println(list.size());
    }
}
