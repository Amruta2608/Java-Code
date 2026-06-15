package ExceptionHanding;

public class NetworkConnectionFailed extends Exception {
    public static void main(String[] args) throws NetworkConnectionFailed {
        boolean networkConnection=false;
        if(!networkConnection)
        {
            throw new NetworkConnectionFailed();

        }
        else
        {
            System.out.println("ATM Connected to the bank server Successfully");
        }

    }
}
