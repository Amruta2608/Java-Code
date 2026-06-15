package Interface;
interface Demo1
{
    void show();
}
 class Demo implements Demo1 {

     public void show() {
         System.out.println("data display");

     }


     public static void main(String[] args) {
         Demo d=new Demo();
         d.show();
     }
     }
