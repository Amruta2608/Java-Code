package Collection;

import java.util.ArrayList;
import java.util.HashSet;

public class SetExample {
    private int rollno;

    public int getRollno() {
        return rollno;
    }

    public void setRollno(int rollno) {
        this.rollno = rollno;
    }

    public static void main(String[] args) {
        SetExample s1=new SetExample();
        s1.setRollno(1);
        SetExample s2=new SetExample();
        s2.setRollno(2);
        SetExample s3=new SetExample();
        s3.setRollno(2);
        SetExample s4=new SetExample();
        s4.setRollno(4);


        HashSet<SetExample> hs = new HashSet<>();

        hs.add(s1);
        hs.add(s2);
        hs.add(s2);
        hs.add(s4);


        for(SetExample i:hs)
        {
            System.out.println(i.getRollno());
        }
        System.out.println("Delete set");
        hs.remove(s1);
        for(SetExample i:hs)
        {
            System.out.println(i.getRollno());
        }
        System.out.println("Update set:");

        if(hs.contains(s4))
        {
            s4.setRollno(5);
        }
        for(SetExample i:hs)
        {
            System.out.println(i.getRollno());
        }


    }
}
