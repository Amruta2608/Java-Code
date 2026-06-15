package Keyword;

public class Demo {
    String name;
    int age;
    Demo()
    {
        this("Amruta Bhanase",17);
        System.out.println("Default called...");
    }

    Demo(String n,int a)
    {
        this.name=n;
        this.age=a;
    }
    void show()
    {
        System.out.println("Nam:"+this.name +"Age:"+this.age);
    }

    public static void main(String[] args) {
        Demo d=new Demo();
        d.show();
    }
}
