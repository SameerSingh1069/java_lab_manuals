package day8;

import java.util.Scanner;

class Account {

    String accountHolder;
    double balance;

    void createAccount() {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Account Holder Name: ");
        accountHolder = sc.nextLine();

        System.out.print("Enter Initial Balance: ");
        balance = sc.nextDouble();
    }

    void deposit(double amount) {

        balance += amount;
    }

    void withdraw(double amount) {

        if (amount <= balance) {
            balance -= amount;
        } else {
            System.out.println("Insufficient Balance.");
        }
    }

    void displayBalance() {

        System.out.println("Current Balance : Rs. " + balance);
    }
}

public class BankAccount {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Account user = new Account();

        user.createAccount();

        System.out.print("Enter amount to deposit: ");
        double depositAmount = sc.nextDouble();
        user.deposit(depositAmount);

        System.out.print("Enter amount to withdraw: ");
        double withdrawAmount = sc.nextDouble();
        user.withdraw(withdrawAmount);

        System.out.println();
        user.displayBalance();

        sc.close();
    }
}