package ExceptionHanding;

public class NestedTry {
    public static void main(String[] args)


    {
        try
        {
            int i=10/2;
            System.out.println(i);
            try {
                String s=null;
                System.out.println(s.length());
            }
            catch (Exception e)
            {
                System.out.println(e);
            }
        }
        catch (Exception e)
        {
            System.out.println(e);
        }
    }
}
