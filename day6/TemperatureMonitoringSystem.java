package day6;

import java.util.Scanner;

public class TemperatureMonitoringSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double[] temperature = new double[7];

        double total = 0;
        double highest;
        double lowest;

        System.out.println("Enter temperature for 7 days:");

        for (int i = 0; i < 7; i++) {
            System.out.print("Day " + (i + 1) + ": ");
            temperature[i] = sc.nextDouble();
        }

        highest = temperature[0];
        lowest = temperature[0];

        for (int i = 0; i < 7; i++) {

            total += temperature[i];

            if (temperature[i] > highest) {
                highest = temperature[i];
            }

            if (temperature[i] < lowest) {
                lowest = temperature[i];
            }
        }

        double average = total / 7;

        System.out.println("\nTemperature Report");
        System.out.println("Highest Temperature : " + highest);
        System.out.println("Lowest Temperature : " + lowest);
        System.out.println("Average Temperature : " + average);

        sc.close();
    }
}