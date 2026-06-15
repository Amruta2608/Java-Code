package polymorphism;
class BaseParent
{
    void show()
    {
        System.out.println("Base Parent method call..");
    }
}
public class Base extends BaseParent{
    void show()
    {
        System.out.println("Base method call...");
    }

    public static void main(String[] args) {
        BaseParent parent=new BaseParent();
        parent.show();

        parent=new Base();
        parent.show();
    }
}
