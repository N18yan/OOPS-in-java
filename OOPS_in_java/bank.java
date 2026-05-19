
// practice banking project with encapsulation

import java.util.Scanner;

 class encaps {
    private double bal = 9000.0;
    private int pass ;

    Scanner s=new Scanner(System.in);

    void deposit(double money)
    {
        System.out.println("Enter bank password :");
        pass = s.nextInt();

        if (pass == 123) {
            bal += money;
            System.err.println("Deposited balance is "+money);
            System.err.println("Total available balance is "+bal);
        }
        else
        {
            System.err.println("invalid password :");
        }
    }

    void withdraw(double money)
    {
        System.out.println("Enter bank password :");
        pass = s.nextInt();

        if (pass == 123) {
            bal -= money;
            System.err.println("withdraw balance is "+money);
            System.err.println("Total available balance is "+bal);
        }
        else
        {
            System.err.println("invalid password :");
        }
    }

    void check_money(double money)
    {
        System.out.println("Enter bank password :");
        pass = s.nextInt();

        if (pass == 123) {
            System.err.println("Available balance is "+bal);
        }
        else
        {
            System.err.println("invalid password :");
        }
    }

}

public class bank
{
    public static void main(String[] args) {
        encaps e=new encaps();

        System.out.println("1. Deposit");
        System.out.println("2. Withdraw");
        System.out.println("3. Chek balance");

        int choise ;
        Scanner s1=new Scanner(System.in);

        switch (s1) {
            case 1 : 
                System.out.println("enter amount :");
                double d1 = s1.nextDouble();
                e.deposit(d1);  
                break;
        
            default:
                break;
        }
    }
}
