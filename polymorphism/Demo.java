package polymorphism;

public class Demo {
    int calculation(int a,int b)
    {
        return a+b;

    }
    int calculation(int a,int b,int c)
    {
        return a+b+c;

    }
    float calculation(float a,float b)
    {
        return a+b;

    }

    public static void main(String[] args) {
        Demo d=new Demo();
        System.out.println("Addtion of 2 int:"+d.calculation(10,20));
        System.out.println("Addition of 3 int:"+d.calculation(10,20,40));
        System.out.println("Addition of 2 floats:"+d.calculation(2.3f,2.3f));

    }
}
