package ExceptionHanding;

import java.util.Scanner;

public class InvalidPin extends Exception {
    public static void main(String[] args) throws InvalidPin{
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter PIN:");
        int pin= sc.nextInt();
        int actualPin=4321;
        if(pin!=actualPin)
        {
            throw new InvalidPin();
        }
        else
        {
            System.out.println("Valid PIN ");
        }

    }
}
