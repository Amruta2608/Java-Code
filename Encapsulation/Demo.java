package Encapsulation;
class Demo1
{
    private String name;
    private String username;
    private String password;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
public class Demo extends Demo1 {
    Demo()
    {
        super.setName("Amruta Bhanase");
        super.setUsername("amrutabhanase@123");
        super.setPassword("1234");
        this.show();
    }
    void show()
    {
        System.out.println("Name:"+super.getName());
        System.out.println("User Name:"+super.getUsername());
        System.out.println("Password"+super.getPassword());
    }

    public static void main(String[] args) {
        Demo d=new Demo();
    }
}
