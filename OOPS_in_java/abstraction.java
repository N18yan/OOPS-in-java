/*
 ❓ What is Abstraction?

✔ Answer:

Abstraction is the process of hiding implementation details and showing only essential features to the user. 
It is achieved using abstract classes and interfaces in Java.
 */

import java.util.Scanner;

// Abstraction
abstract class Bank {

    public String name = "My_bank";
    public String ifsc = "My_bank_1233";

    public void BankDetails() {
        System.out.println("My bank name is: " + name + " and IFSC code is: " + ifsc);
    }

    abstract void deposit(double money);
    abstract void withdraw(double money);
    abstract void checkBalance();
}

public class abstraction extends Bank {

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
            if (money <= bal) {
                bal -= money;
                System.out.println("Withdraw Money: " + money);
                System.out.println("Total Balance: " + bal);
            } else {
                System.out.println("Insufficient balance");
            }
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
            System.out.println("Incorrect password");
        }
    }

    public static void main(String[] args) {

        abstraction b = new abstraction();
        Scanner s2 = new Scanner(System.in);

        int ch;

        System.out.println("1. Deposit");
        System.out.println("2. Withdraw");
        System.out.println("3. Check Balance");

        System.out.print("Enter your choice: ");
        ch = s2.nextInt();

        switch (ch) {

            case 1:
                System.out.print("Enter amount: ");
                double d = s2.nextDouble();
                b.deposit(d);
                break;

            case 2:
                System.out.print("Enter amount: ");
                double w = s2.nextDouble();
                b.withdraw(w);
                break;

            case 3:
                b.checkBalance();
                break;

            default:
                System.out.println("Invalid choice");
        }
    }
}







/*
Let’s break your abstraction program step by step in a simple, interview-ready way.

🧠 1. What is this program doing overall?

This program simulates a Bank system using:

Abstraction (abstract class)
Basic ATM operations:
Deposit
Withdraw
Check Balance

👉 The idea is:
User only sees what to do, not how it works internally.

🏦 2. Abstract class: Bank
abstract class Bank
👉 What it means:
Bank is a blueprint
It cannot be used directly (you cannot create object of it)
It defines rules for child classes
📌 Variables in Bank
public String name = "My_bank";
public String ifsc = "My_bank_1233";

👉 These are common details for all banks.

📌 Concrete method
public void BankDetails()
✔ Purpose:
Shows bank information
Already implemented in parent class

👉 This is NOT abstraction (because it has body)

📌 Abstract methods (MOST IMPORTANT)
abstract void deposit(double money);
abstract void withdraw(double money);
abstract void checkBalance();
✔ Meaning:
Only declared, NOT defined
Child class MUST implement them

👉 This is actual abstraction:

hiding implementation, showing only method names

👶 3. Child class: abstraction
public class abstraction extends Bank

👉 This class:

Inherits Bank
Provides actual implementation
💰 4. Variables in child class
private double bal = 5000;
private int passwd;
Meaning:
bal → account balance (hidden = encapsulation)
passwd → password input
🧾 5. Scanner object
Scanner s = new Scanner(System.in);

👉 Used to take user input at runtime.

💳 6. deposit method
public void deposit(double money)
Flow:
Ask password
If correct (123):
Add money to balance
Show updated balance
Else:
Show error
💸 7. withdraw method
public void withdraw(double money)
Flow:
Ask password
Check password
Check balance availability
Deduct money
Show remaining balance
🔍 8. checkBalance method
public void checkBalance()
Flow:
Ask password
If correct:
Display balance
▶️ 9. main method (program execution)
public static void main(String[] args)
What happens here:
Step 1: Create object
abstraction b = new abstraction();

👉 Now you can access bank functions

Step 2: Show menu
1. Deposit
2. Withdraw
3. Check Balance
Step 3: Take user choice
ch = s2.nextInt();
Step 4: switch case
Choice	Action
1	deposit
2	withdraw
3	check balance
🎯 10. Where abstraction is used?

✔ Abstract class (Bank)
✔ Abstract methods (no implementation)
✔ Child class defines logic

👉 So user only interacts with:

deposit()
withdraw()
checkBalance()

But does NOT see internal logic → ABSTRACTION

🧠 FINAL INTERVIEW ANSWER

You can say:

“This program demonstrates abstraction in Java using an abstract class Bank. It defines abstract methods without implementation, which are implemented in the child class. The user only interacts with banking operations like deposit, withdraw, and check balance, while internal logic like password validation and balance updates is hidden.”
*/