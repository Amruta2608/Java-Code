package Abstraction;
abstract class BuyNow
{
    abstract void checksStock(int stock);
    abstract void processPay(double amt);
    abstract void generateInvoice(String n,int quantity,double amt);
    abstract void updatesInventory(int s,int q);

}
public class Shop  extends BuyNow {
    void checksStock(int stock)
    {
        if(0<=stock)
        {
            System.out.println("Stocks Available");
        }
        else
        {
            System.out.println("Out of Stock");
        }
    }

    @Override
    void updatesInventory(int s, int q) {
        System.out.println("Total Stock:"+s);
        System.out.println("Product Quantity:"+q);
        s-=q;
        System.out.println("Updates Inventory...");
        System.out.println("remaining Stock:"+s);
    }

    void processPay(double amt)
    {
        System.out.println("Payment Amount:"+amt);

    }


    void generateInvoice(String n,int quantity,double amt)
    {
        System.out.println("Product Name:"+n);
        System.out.println("Product Amount:"+amt);
        System.out.println("Quantity:"+quantity);
        System.out.println("Total :"+amt);

    }

    public static void main(String[] args) {
        Shop s=new Shop();
        System.out.println("--------Check Stock-----------");
        s.checksStock(10);
        System.out.println("---------Upadates Inventory----------");
        s.updatesInventory(10,1);
        System.out.println("--------payment process-----------");
        s.processPay(75000.00);
        System.out.println("---------Generate Invoice----------");
        s.generateInvoice("Laptop",1,75000.00);
    }

}
