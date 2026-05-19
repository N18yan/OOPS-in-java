
/*
 ❓ What is Encapsulation?

✔ Answer:

Encapsulation is the process of wrapping data (variables) and methods into a single unit (class) 
and restricting direct access using private variables and public methods.

Encapsulation is a mechanism through which we bind data members(variable) and methods(fuction) into a single unit.
*/

import java.util.Scanner;

class Encapsulation {

    private double bal = 5000;
    private int passwd;

    Scanner s = new Scanner(System.in);

    public void deposit(double money) {
        System.out.print("Enter password: ");
        passwd = s.nextInt();

        if (passwd == 123) {
            bal += money;
            System.out.println("Deposited Money: " + money);
            System.out.println("Total Balance: " + bal);
        } else {
            System.out.println("Wrong password");
        }
    }

    public void withdraw(double money) {
        System.out.print("Enter password: ");
        passwd = s.nextInt();

        if (passwd == 123) {
            bal -= money;
            System.out.println("Withdrawn Money: " + money);
            System.out.println("Total Balance: " + bal);
        } else {
            System.out.println("Wrong password");
        }
    }

    public void checkBalance() {
        System.out.print("Enter password: ");
        passwd = s.nextInt();

        if (passwd == 123) {
            System.out.println("Total Balance: " + bal);
        } else {
            System.out.println("Wrong password");
        }
    }
    
    //	public static void main(String[] args) {
//	
//	encapsulation e=new encapsulation();
//	e.Deposite(2000);
//	e.Withdraw(1000);
//	e.check_Balance();   // we can execute program till here without creating another class just for practice only
//}

}

public class EncapsulationDemo {
    public static void main(String[] args) {

        Encapsulation e = new Encapsulation();

        int ch;
        Scanner s2 = new Scanner(System.in);

        System.out.println("1. Deposit");
        System.out.println("2. Withdraw");
        System.out.println("3. Check Balance");

        System.out.print("Enter your choice: ");
        ch = s2.nextInt();

        switch (ch) {
            case 1:
                e.deposit(1000);
                break;

            case 2:
                e.withdraw(2000);
                break;

            case 3:
                e.checkBalance();
                break;

            default:
                System.out.println("Invalid choice");
        
//        case 1:
//            System.out.print("Enter deposit amount: ");
//            double dep = s2.nextDouble();   // runtime input
//            e.deposit(dep);
//            break;
//
//        case 2:
//            System.out.print("Enter withdraw amount: ");
//            double wd = s2.nextDouble();    // runtime input
//            e.withdraw(wd);
//            break;
//
//        case 3:
//            e.checkBalance();
//            break;
//
//        default:
//            System.out.println("Invalid choice");
        }
    }
}