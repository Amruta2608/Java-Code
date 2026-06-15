package polymorphism;
class Area
{
    void calculation(float r)
    {
        System.out.println("Area of Circle:"+3.14*r*r);
    }
}

public class Circle1 extends Area {
    void calculation(float r)
    {

        System.out.println("Dimeter of circle:"+r*2);

    }
    public static void main(String[] args) {
        float r=3.2f;
        Area a=new Area();
        a.calculation(r);

        a=new Circle1();
        a.calculation(r);


    }

}
