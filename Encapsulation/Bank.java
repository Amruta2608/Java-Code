package Encapsulation;
class BankDetails
{
    private String name;
    private String address;
    private double loneOfInterest;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public double getLoneOfInterest() {
        return loneOfInterest;
    }

    public void setLoneOfInterest(double loneOfInterest) {
        this.loneOfInterest = loneOfInterest;
    }
}
public class Bank extends BankDetails{
    Bank(String n,String a,double l) {
        super.setName(n);
        super.setAddress(a);
        super.setLoneOfInterest(l);
        this.show();
    }
    void show()
    {
        System.out.println("Bnk Name:"+super.getName());
        System.out.println("Bank Address"+super.getAddress());
        System.out.println("Lone of interest:"+super.getLoneOfInterest());
    }

    public static void main(String[] args) {
        Bank b=new Bank("BOI","Kolhapur",20000.00);
        System.out.println("________________________");
        Bank b1=new Bank("BOM","Hupari",25500.00);
        System.out.println("________________________");
        Bank b2=new Bank("ICICI","Ichalkranji",40000.00);
        System.out.println("________________________");
        Bank b3=new Bank("HDFC","Pune",26000.00);


    }

}
