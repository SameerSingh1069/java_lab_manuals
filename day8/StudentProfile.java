package day8;

import java.util.Scanner;

class Student {

    int rollNo;
    String name;
    String course;
    double cgpa;

    void getDetails() {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Roll Number: ");
        rollNo = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name: ");
        name = sc.nextLine();

        System.out.print("Enter Course: ");
        course = sc.nextLine();

        System.out.print("Enter CGPA: ");
        cgpa = sc.nextDouble();
    }

    void displayDetails() {

        System.out.println("\nStudent Details");
        System.out.println("-----------------------");
        System.out.println("Roll Number : " + rollNo);
        System.out.println("Name        : " + name);
        System.out.println("Course      : " + course);
        System.out.println("CGPA        : " + cgpa);
    }
}

public class StudentProfile {

    public static void main(String[] args) {

        Student s1 = new Student();

        s1.getDetails();
        s1.displayDetails();
    }
}