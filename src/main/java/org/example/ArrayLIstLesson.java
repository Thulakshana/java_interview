package org.example;

import java.util.ArrayList;

public class ArrayLIstLesson {

    public static void main(String[]args){
        ArrayList<String> list=new ArrayList<>();
        ArrayList<Integer> list2=new ArrayList<>();

        list2.add(10);
        list2.add(20);
        list2.add(30);

        System.out.println(list2.size());

        System.out.println(list2.get(0));

        list2.set(2,50);

        System.out.println(list2.get(2));

        list2.remove(2);

        System.out.println(list2.size());

        System.out.println(list2.contains(10));

        System.out.println(list2.indexOf(20));





    }
}
