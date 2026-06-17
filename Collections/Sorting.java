package Collections;

import java.util.ArrayList;
import java.util.Collections;

public class Sorting {
    public static void main(String[] args) {
        ArrayList<Integer> al = new ArrayList<>();

        al.add(10);
        al.add(70);
        al.add(30);
        al.add(90);
        System.out.println("AarrayList:");
        for (Integer i : al) {
            System.out.println(i);
        }
        System.out.println("Sorting List:");
        Collections.sort(al);
        for (Integer i : al) {
            System.out.println(i);
        }
        System.out.println("Maximum element:"+Collections.max(al));
        System.out.println("Minimum element:"+Collections.min(al));

    }
}
