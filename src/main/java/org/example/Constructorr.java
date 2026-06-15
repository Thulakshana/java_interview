package org.example;

public class Constructorr {
    String name;
    int age;

    Constructorr(String name,int age){
        this.name=name;
        this.age=age;
    }

    public static void main(String[]args){
        Constructorr app1=new Constructorr("tghula",77);
        System.out.println(app1.name);
        System.out.println(app1.age);
    }

}
