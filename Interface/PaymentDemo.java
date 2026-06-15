package Interface;
interface Payment
{
    void pay();
}
class CreditCard implements Payment
{

    @Override
    public void pay() {
        System.out.println("Payment Using CreditCard");
    }
}
class UPI implements Payment
{

    @Override
    public void pay() {
        System.out.println("Payment Using UPI");
    }
}
class DebitCard implements Payment
{

    @Override
    public void pay() {
        System.out.println("Payment Using DebitCard");
    }
}
public class PaymentDemo
{
    public static void main(String[] args) {
        CreditCard c=new CreditCard();
        c.pay();
        UPI u=new UPI();
        u.pay();
        DebitCard d=new DebitCard();
        d.pay();


    }


}
