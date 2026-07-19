package day6;

import java.util.Scanner;

public class StudentAttendanceTracker {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] attendance = new int[5];
        int totalPresent = 0;

        System.out.println("Enter attendance for 5 days.");
        System.out.println("Enter 1 for Present and 0 for Absent.");

        for (int i = 0; i < 5; i++) {
            System.out.print("Day " + (i + 1) + ": ");
            attendance[i] = sc.nextInt();

            totalPresent += attendance[i];
        }

        double percentage = (totalPresent / 5.0) * 100;

        System.out.println("\nAttendance Summary");
        System.out.println("Total Present Days : " + totalPresent);
        System.out.printf("Attendance Percentage : %.2f%%\n", percentage);

        sc.close();
    }
}