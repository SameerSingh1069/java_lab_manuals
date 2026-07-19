package day2;

import java.util.Scanner;

public class OnlineOrderBillCalculator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double itemPrice;
        int quantity;
        double deliveryCharge;
        double discountPercentage;

        System.out.print("Enter Item Price: ");
        itemPrice = sc.nextDouble();

        System.out.print("Enter Quantity: ");
        quantity = sc.nextInt();

        System.out.print("Enter Delivery Charge: ");
        deliveryCharge = sc.nextDouble();

        System.out.print("Enter Discount Percentage: ");
        discountPercentage = sc.nextDouble();

        double subtotal = itemPrice * quantity;

        double discountAmount =
                (subtotal * discountPercentage) / 100;

        double amountAfterDiscount =
                subtotal - discountAmount;

        double finalAmount =
                amountAfterDiscount + deliveryCharge;

        System.out.println("\nORDER BILL");
        System.out.println("---------------------");

        System.out.printf("Subtotal             : Rs. %.2f\n", subtotal);
        System.out.printf("Discount             : Rs. %.2f\n", discountAmount);
        System.out.printf("Delivery Charge      : Rs. %.2f\n", deliveryCharge);
        System.out.printf("Final Payable Amount : Rs. %.2f\n", finalAmount);

        sc.close();
    }
}