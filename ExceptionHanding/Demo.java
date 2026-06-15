package ExceptionHanding;

public class Demo {

    public static void main(String[] args) {
        try{
            System.out.println("Befor Exception");
            String s=null;

            System.out.println(s.length());
            System.out.println("After Excption");
        }
        catch (Exception e)
        {
            System.out.println(e);
        }
        finally {
            System.out.println("Before");
            System.exit(0);
            System.out.println("After");
        }
    }
}
