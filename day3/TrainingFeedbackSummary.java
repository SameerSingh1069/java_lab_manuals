package day3;

import java.util.Scanner;

public class TrainingFeedbackSummary {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Reading Input
        System.out.print("Enter Student Name: ");
        String studentName = sc.nextLine();

        System.out.print("Content Rating (1-5): ");
        int contentRating = sc.nextInt();

        System.out.print("Explanation Rating (1-5): ");
        int explanationRating = sc.nextInt();

        System.out.print("Practical Rating (1-5): ");
        int practicalRating = sc.nextInt();

        // Processing
        int totalRating =
                contentRating + explanationRating + practicalRating;

        double averageRating = totalRating / 3.0;

        // Output
        System.out.println("\nTRAINING FEEDBACK");
        System.out.println("--------------------------");
        System.out.println("Student Name   : " + studentName);
        System.out.println("Content        : " + contentRating + "/5");
        System.out.println("Explanation    : " + explanationRating + "/5");
        System.out.println("Practical Work : " + practicalRating + "/5");

        System.out.printf("Average Rating : %.2f/5\n", averageRating);

        sc.close();
    }
}