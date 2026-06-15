package ExceptionHanding;

public class Arithmatic {
    public static void main(String[] args) {
        try
        {
            int a =10;
            int b=a/0;
            System.out.println("Answer:"+b);
        }
        catch (Exception e)
        {
            System.out.println(e);
        }
    }
}
