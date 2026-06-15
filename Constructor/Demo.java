package Constructor;

public class Demo {
    Demo()
    {
        this(10,20);
        System.out.println("Default Constructor");

    }
    Demo(int a,int b)
    {
        System.out.println("Addition:"+(a+b));
    }

    public static void main(String[] args) {
        Demo d=new Demo();
    }
}
