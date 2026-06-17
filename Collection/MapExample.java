package Collection;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class MapExample {
    public static void main(String[] args) {
        HashMap<Integer,String> hm=new HashMap<Integer,String>();
        hm.put(1,"Amruta");
        hm.put(2,"Riya");
        hm.put(null,"Nisha");
        hm.put(3,"Neha");
        hm.put(3,"Ashlesha");
        hm.put(4,"Ashlesha");
        for(Map.Entry<Integer,String> e:hm.entrySet())
        {
            System.out.println(e.getKey()+" "+e.getValue());
        }
    }
}
