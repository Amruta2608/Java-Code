package Collection;

import java.util.ArrayList;

public class StudentRecord {
    public static void main(String[] args) {
        ArrayList<Integer> al=new ArrayList<>();
        al.add(null);
        al.add(10);
        al.add(20);
        al.add(30);
        al.add(40);
        al.add(10);
        System.out.println("AarrayList:"+al);
        for (Integer i:al)
        {
            System.out.println(i);
        }
        al.set(0,14);
        for (Integer i:al)
        {
            System.out.println(i);
        }


    }
}
