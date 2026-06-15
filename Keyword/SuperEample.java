package Keyword;
class Parent
{
    int a=30;
    Parent(int number)
    {
        System.out.println("parent class constructor called..."+number);
    }
    int calculation(int number)
    {
        return number*number;
    }
}
public class SuperEample extends Parent{
    int number;
    SuperEample(int n)
    {
        super(n);
        this.number=n;
        System.out.println("current class variable:"+this.number);
        System.out.println("parent class variable:"+super.a);
        System.out.println("parent class method :"+super.calculation(n));
    }

    public static void main(String[] args) {
        SuperEample s=new SuperEample(20);
    }
}
