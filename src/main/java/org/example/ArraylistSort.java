package org.example;
import java.util.Collections;
import java.util.ArrayList;

public class ArraylistSort {
    public static void main(String[]args){
        ArrayList<Integer> marks=new ArrayList<>();
        marks.add(100);
        marks.add(1);
        marks.add(102);

        Collections.sort(marks);
        System.out.println(marks);

    }
}
