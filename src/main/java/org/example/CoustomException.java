package org.example;

public class CoustomException extends Exception {
    CoustomException(String message){
        super(message);
    }
    public class mainn{
        static void add(int age) throws CoustomException{
            if(age<0){
                throw new CoustomException("invalid age");
            }
            System.out.println("eligible");
        }


    }

}
