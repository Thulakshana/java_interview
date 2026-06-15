package org.example;

public class MethodOverriding {
    void cal(){
        System.out.println("non");
    }
    void cal(int a){
        System.out.println(a);
    }

    public static void main (String[]args){
        MethodOverriding app1=new MethodOverriding();
        app1.cal();
        app1.cal(5);

    }
}
