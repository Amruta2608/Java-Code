package Collection;

import java.util.ArrayList;

public class Student {
    int id;
    String name;

    Student(int i, String n) {
        this.id = i;
        this.name = n;

    }

    public static void main(String[] args) {
        Student s = new Student(03, "Amruta");
        Student s1 = new Student(02, "Riya");
        Student s2 = new Student(04, "Nisha");
        Student s3=new Student(02,null);
        Student s4=new Student(03,"Amruta");
        ArrayList<Student> al = new ArrayList<>();
        al.add(s);
        al.add(s1);
        al.add(s2);
        al.add(s3);
        al.add(s4);

     /*   for (Student i : al) {
            System.out.println("Id:"+i.id+" "+"Name:"+i.name);
        }
        System.out.println(" ");
        System.out.println("Delete Data");
        al.remove(4);
        for (Student i : al) {
            System.out.println("Id:"+i.id+" "+"Name:"+i.name);
        }

*/
        for (Student i : al) {
            if (i.id == 03) {
                i.name = "ll";
                break;
            }
        }
            //After update list
            for (Student ii:al){
                System.out.println("Id:" + ii.id + " " + "Name:" + ii.name);

        }
    }
}