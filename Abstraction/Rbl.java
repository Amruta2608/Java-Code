package Abstraction;
abstract class Bank
{
    int bal=100;
    void show()
    {
        System.out.println("Balance:"+bal);
    }
}
public class Rbl extends Bank{
    void show()
    {
        System.out.println("Data display");
    }
    public static void main(String[] args) {
        Rbl r=new Rbl();
        r.show();
    }
}
