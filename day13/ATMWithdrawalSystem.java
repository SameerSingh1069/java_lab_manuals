package day13;

import java.util.Scanner;

public class ATMWithdrawalSystem {

    @SuppressWarnings("resource")
	public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double balance = 10000;

        try {

            System.out.print("Enter amount to withdraw: ");
            double amount = sc.nextDouble();

            if (amount > balance) {
                throw new Exception("Insufficient Balance!");
            }

            balance = balance - amount;

            System.out.println("Withdrawal Successful.");
            System.out.println("Remaining Balance : Rs. " + balance);

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        sc.close();
    }
}