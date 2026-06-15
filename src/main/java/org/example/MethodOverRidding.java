package org.example;



public class MethodOverRidding {
    public class animal{
        void sound(){
            System.out.println("animal make sound");
        }
    }

    public class dog extends animal{
        @Override
        void sound(){
            System.out.println("bark");
        }
    }
    public static void main(String[] args) {

    }
}
