package day14;

import java.util.Scanner;

public class StudentReportCardGenerator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] marks = new int[5];
        int total = 0;

        System.out.println("Enter marks of 5 subjects:");

        for (int i = 0; i < 5; i++) {

            System.out.print("Subject " + (i + 1) + ": ");
            marks[i] = sc.nextInt();

            total += marks[i];
        }

        double percentage = total / 5.0;

        System.out.println("\nREPORT CARD");
        System.out.println("----------------------");
        System.out.println("Total Marks : " + total);
        System.out.printf("Percentage : %.2f%%\n", percentage);

        if (percentage >= 40) {
            System.out.println("Result : PASS");
        } else {
            System.out.println("Result : FAIL");
        }

        sc.close();
    }
}