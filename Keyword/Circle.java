package Keyword;
class Parent1
{
   float pi=3.14f;
   float dimeter(float r)
   {
       return r*2;
   }
}
public class Circle extends Parent1 {
    Circle(float r)
    {
        System.out.println("Area of circle:"+super.pi*r*r);
        System.out.println("dimeter of circle:"+super.dimeter(r));
    }

    public static void main(String[] args) {
        Circle c=new Circle(4.2f);
    }
}
