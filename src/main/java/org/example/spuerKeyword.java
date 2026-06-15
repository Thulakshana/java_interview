package org.example;

public class spuerKeyword {
    class a{
        int x=10;
    }
    class b extends a{
        void nanme(){
            System.out.println(super.x);
        }
        int x=100;
    }
    public void main(String[] args) {
        b obj=new b();
        obj.nanme();
        System.out.println(obj.x);

    }
}
