package ExceptionHanding;

public class InsufficientBalance extends Exception{
    public static void main(String[] args) throws InsufficientBalance{
        int bal=2000;
        int withdrowAmt=5000;
        if(withdrowAmt>bal)
        {
            throw new InsufficientBalance();
        }
        else {
            System.out.println("sufficient Balance");
        }
    }
}
