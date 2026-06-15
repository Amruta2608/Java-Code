package Collection;

import java.util.ArrayList;

public class OnlineShop {
    int price;
    String name;
    OnlineShop(int p,String n)
    {
        this.price=p;
        this.name=n;
    }

    public static void main(String[] args) {
        OnlineShop o=new OnlineShop(200,"Bottal");
        OnlineShop o1=new OnlineShop(600,"Bag");
        OnlineShop o2=new OnlineShop(40000,"Laptop");
        ArrayList<OnlineShop> al=new ArrayList<>();
        al.add(o);
        al.add(o1);
        al.add(o2);
        //Add element
        for (OnlineShop i : al) {
            System.out.println("Price:"+i.price+" "+"Product Name:"+i.name);
        }
        System.out.println(" ");
        // Upadate list
        for (OnlineShop i : al) {
            if (i.price == 40000) {
                i.name = "Mobile";
                break;
            }
        }
        //After update list
        for (OnlineShop ii:al){
            System.out.println("Price:" + ii.price+ " " + "Product Name:" + ii.name);

        }
        System.out.println(" ");
        //Delete List
        al.remove(1);
        for (OnlineShop i : al) {
            System.out.println("Price:"+i.price+" "+"Product Name:"+i.name);
        }

    }
}
