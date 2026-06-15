package org.example;

public class Encapsulaton {
    private String name;
    private int age;

    public void setName(String name){
        this.name=name;
    }
    public void setAge(int age){
        this.age=age;
    }

    public String getName(){
        return name;
    }

    public int getAge(){
        return age;
    }
    public static void main(String[]args){
        Encapsulaton app1=new Encapsulaton();
        app1.setName("thula");
        app1.setAge(55);

        System.out.println(app1.getName());
        System.out.println(app1.getAge());


    }

}
