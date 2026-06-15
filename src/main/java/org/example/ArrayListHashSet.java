package org.example;

import java.util.ArrayList;
import java.util.HashSet;

public class ArrayListHashSet {
    public static void main(String[] args){
        ArrayList<String> names=new ArrayList<>();
        names.add("sihara");
        names.add("dewmini");
        names.add("amarasiri");
        names.add("sihara");

        System.out.println("bofore "+names);

        HashSet<String> name=new HashSet<>(names);
        System.out.println("after :"+name);


    }
}
