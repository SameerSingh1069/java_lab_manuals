package day6;

import java.util.Scanner;

public class WeeklySalesAnalyzer {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double[] sales = new double[7];

        double total = 0;
        double highest;
        double lowest;

        System.out.println("Enter sales for 7 days:");

        for (int i = 0; i < 7; i++) {
            System.out.print("Day " + (i + 1) + ": ");
            sales[i] = sc.nextDouble();
        }

        highest = sales[0];
        lowest = sales[0];

        for (int i = 0; i < 7; i++) {

            total += sales[i];

            if (sales[i] > highest) {
                highest = sales[i];
            }

            if (sales[i] < lowest) {
                lowest = sales[i];
            }
        }

        double average = total / 7;

        System.out.println("\nSales Report");
        System.out.println("Total Sales : " + total);
        System.out.println("Average Sales : " + average);
        System.out.println("Highest Sales : " + highest);
        System.out.println("Lowest Sales : " + lowest);

        sc.close();
    }
}