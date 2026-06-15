package Abstraction;
abstract class ATM
{
    abstract
    void withdrow(double amt);
    abstract void checkbalance();
}

public class BankATM extends ATM {
    private double bal=10000;
    void withdrow(double amt) {
        if (amt <= bal) {
            bal -= amt;
            System.out.println("withdrow:" + amt);
        } else {
            System.out.println("Insufficient balance");
        }
    }
        void checkbalance()
        {

            System.out.println("Remaining Balance:"+bal);
        }

    public static void main(String[] args) {
        BankATM b=new BankATM();
        b.withdrow(10000);
        b.checkbalance();


    }
}
