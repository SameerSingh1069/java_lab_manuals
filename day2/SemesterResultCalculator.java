package day2;

import java.util.Scanner;

public class SemesterResultCalculator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int subject1, subject2, subject3, subject4, subject5;

        System.out.print("Enter marks of Subject 1: ");
        subject1 = sc.nextInt();

        System.out.print("Enter marks of Subject 2: ");
        subject2 = sc.nextInt();

        System.out.print("Enter marks of Subject 3: ");
        subject3 = sc.nextInt();

        System.out.print("Enter marks of Subject 4: ");
        subject4 = sc.nextInt();

        System.out.print("Enter marks of Subject 5: ");
        subject5 = sc.nextInt();

        int total = subject1 + subject2 + subject3 + subject4 + subject5;

        double percentage = (total / 500.0) * 100;

        boolean isPassed = percentage >= 40;

        System.out.println("\nSEMESTER RESULT");
        System.out.println("---------------------");
        System.out.println("Total Marks : " + total + " / 500");
        System.out.printf("Percentage : %.2f%%\n", percentage);

        if (isPassed) {
            System.out.println("Result : PASS");
        } else {
            System.out.println("Result : FAIL");
        }

        sc.close();
    }
}