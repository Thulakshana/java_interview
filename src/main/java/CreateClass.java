public class CreateClass {
    String name;
    int age;

    void setData(String name,int age){
        this.age=age;
        this.name=name;
    }

    void DisplayName(){
        System.out.println("name is "+name);
        System.out.println("age is "+age);
    }

    public static void main(String[] args)
    {
        CreateClass app1=new CreateClass();
        app1.setData("thulakshana",20);
        app1.DisplayName();


    }
}
