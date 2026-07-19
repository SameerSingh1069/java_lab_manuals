package day7;

import java.util.Scanner;

public class ProductReviewAnalyzer {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your review: ");
        String review = sc.nextLine();

        int characters = review.length();

        String[] words = review.split(" ");
        int wordCount = words.length;

        System.out.println("\nReview Analysis");
        System.out.println("Total Characters : " + characters);
        System.out.println("Total Words      : " + wordCount);

        if (review.toLowerCase().contains("good")) {
            System.out.println("The word 'good' is present.");
        } else {
            System.out.println("The word 'good' is not present.");
        }

        sc.close();
    }
}