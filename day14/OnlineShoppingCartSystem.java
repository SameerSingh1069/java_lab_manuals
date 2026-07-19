package day14;

import java.util.Scanner;

public class OnlineShoppingCartSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double totalBill = 0;

        System.out.print("How many items do you want to buy? ");
        int numberOfItems = sc.nextInt();

        for (int i = 1; i <= numberOfItems; i++) {

            System.out.print("\nEnter price of item " + i + ": ");
            double price = sc.nextDouble();

            System.out.print("Enter quantity: ");
            int quantity = sc.nextInt();

            totalBill += price * quantity;
        }

        System.out.println("\nShopping Summary");
        System.out.println("----------------------");
        System.out.println("Total Amount = Rs. " + totalBill);

        sc.close();
    }
}