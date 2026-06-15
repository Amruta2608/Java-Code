package Inhertance;
class  SuperParent
{
   public void show()
    {
        System.out.println("Super class");
    }
}
class Parent extends SuperParent
{
   public void parent()
    {
        System.out.println("Parent class");
    }
}
public class Main extends Parent {
    public static void main(String[] args) {
        Main m=new Main();
        m.parent();
        m.show();

    }
}
