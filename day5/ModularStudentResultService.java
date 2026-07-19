package day5;

import java.util.Scanner;

public class ModularStudentResultService {

    // Method to calculate total marks
    public static int calculateTotal(int m1, int m2,
                                     int m3, int m4, int m5) {
        return m1 + m2 + m3 + m4 + m5;
    }

    // Method to calculate percentage
    public static double calculatePercentage(int total,
                                             int maximumMarks) {
        return (total * 100.0) / maximumMarks;
    }

    // Method to check pass/fail
    public static boolean isPassed(double percentage) {
        return percentage >= 40;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Marks of Subject 1: ");
        int m1 = sc.nextInt();

        System.out.print("Enter Marks of Subject 2: ");
        int m2 = sc.nextInt();

        System.out.print("Enter Marks of Subject 3: ");
        int m3 = sc.nextInt();

        System.out.print("Enter Marks of Subject 4: ");
        int m4 = sc.nextInt();

        System.out.print("Enter Marks of Subject 5: ");
        int m5 = sc.nextInt();

        int total = calculateTotal(m1, m2, m3, m4, m5);
        double percentage = calculatePercentage(total, 500);
        boolean result = isPassed(percentage);

        System.out.println("\nSTUDENT RESULT");
        System.out.println("Total Marks : " + total);
        System.out.printf("Percentage : %.2f%%\n", percentage);

        if (result) {
            System.out.println("Status : PASS");
        } else {
            System.out.println("Status : FAIL");
        }

        sc.close();
    }
}