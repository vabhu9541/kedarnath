package day11;

import java.util.Scanner;

class BankAccount {

    int accountNumber;
    String holderName;
    double balance;

    void readData(Scanner sc) {

        System.out.print("Account Number: ");
        accountNumber = sc.nextInt();
        sc.nextLine();

        System.out.print("Holder Name: ");
        holderName = sc.nextLine();

        while (true) {

            System.out.print("Opening Balance: ");
            balance = sc.nextDouble();

            if (balance >= 0)
                break;
            else
                System.out.println("Balance cannot be negative.");
        }
    }

    void deposit(double amount) {

        if (amount > 0)
            balance += amount;
        else
            System.out.println("Invalid Deposit Amount.");
    }

    void withdraw(double amount) {

        if (amount <= 0)
            System.out.println("Invalid Withdrawal Amount.");
        else if (amount > balance)
            System.out.println("Insufficient Balance.");
        else
            balance -= amount;
    }

    void displayAccount() {

        System.out.println("\nACCOUNT SUMMARY");
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Holder: " + holderName);
        System.out.printf("Final Balance: Rs. %.2f%n", balance);
    }
}

public class BankAccountOperations {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        BankAccount account1 = new BankAccount();
        BankAccount account2 = new BankAccount();

        System.out.println("Enter Details of Account 1");
        account1.readData(sc);

        System.out.print("Deposit Amount: ");
        account1.deposit(sc.nextDouble());

        System.out.print("Withdrawal Amount: ");
        account1.withdraw(sc.nextDouble());

        account1.displayAccount();

        System.out.println("\nEnter Details of Account 2");
        account2.readData(sc);

        System.out.print("Deposit Amount: ");
        account2.deposit(sc.nextDouble());

        System.out.print("Withdrawal Amount: ");
        account2.withdraw(sc.nextDouble());

        account2.displayAccount();

        sc.close();
    }
}