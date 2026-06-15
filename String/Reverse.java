package String;

public class Reverse {
    String reverse(String s)
    {
        String r="";
        for(int i=s.length()-1;i>=0;i--)
        {
            r+=s.charAt(i);
        }
        return r;
    }

    public static void main(String[] args) {
        Reverse r=new Reverse();
        System.out.println(r.reverse("Code Crafter"));
    }

}
