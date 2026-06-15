package ExceptionHanding;

public class MultipleCatch {
    public static void main(String[] args) {
        try
        {
            int i=10/0;
            System.out.println(i);
        }
        catch (NullPointerException e)
        {
            System.out.println(e);
        }
        catch (ArithmeticException e)
        {
            System.out.println(e);
        }
    }
}
