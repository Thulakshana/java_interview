package org.example;

public class Inherit {
    public void eat(){
        System.out.println("eating");
    }

   public static class dog extends Inherit{
        public void bark(){
            System.out.println("bark");
        }
   }
   public static void main(String[]args){
        dog app1=new dog();
        app1.bark();
        app1.eat();

   }
}
