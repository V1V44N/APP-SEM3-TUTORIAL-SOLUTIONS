package Student;

public class student {
    String name;
    String regno;
    int age;
    public student(String name, String regno, int age){
        this.name=name;
        this.regno=regno;
        this.age=age;
    }
    public void display(){
        System.out.println("name:"+name);
        System.out.println("regno:"+ regno);
        System.out.println("age:"+age);
    }
}
