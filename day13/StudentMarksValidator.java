package day13;

import java.util.Scanner;

public class StudentMarksValidator {

    @SuppressWarnings("resource")
	public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {

            System.out.print("Enter marks (0 to 100): ");
            int marks = sc.nextInt();

            if (marks < 0 || marks > 100) {
                throw new Exception("Invalid Marks!");
            }

            System.out.println("Marks entered successfully.");

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        sc.close();
    }
}