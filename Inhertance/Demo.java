package Inhertance;
class Parent1 {
    void parent1() {
        System.out.println("Parent class");
    }
}
class Child1 extends Parent1
{
    void show1()
    {
        System.out.println("Child1 class");
    }
}
class Child2 extends Parent1
{
    void show2()
    {
        System.out.println("Child2 class");
    }
}

public class Demo {
    public static void main(String[] args) {
        Child1 d=new Child1();
        d.parent1();
        d.show1();
        Child2 d1=new Child2();
        d1.parent1();
        d1.show2();


    }
}
