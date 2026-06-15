package ExceptionHanding;

public class Propogation {
    void show() throws Exception
    {
        int i=5/0;
        System.out.println(i);
    }
    void display() throws Exception
    {
        show();
    }
    void get() throws Exception
    {
        display();
    }

    public static void main(String[] args) throws Exception {
        Propogation p=new Propogation();
        p.get();
    }
}
