package polymorphism;

public class Circle {
    float dimeter(float r)
    {
        return r*2;
    }
    double area(float r)
    {
        return 3.14*r*r;
    }

    public static void main(String[] args) {
        Circle c=new Circle();
        System.out.println("Dimeter:"+c.dimeter(5.2f));
        System.out.println("Circle Area:"+c.area(5.4f));

    }
}
