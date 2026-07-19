package day7;

import java.util.Scanner;

public class EmailValidator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your email address: ");
        String email = sc.nextLine();

        if (email.contains("@") && email.contains(".")) {

            int index = email.indexOf("@");

            String username = email.substring(0, index);
            String domain = email.substring(index + 1);

            System.out.println("\nValid Email Address");
            System.out.println("Username : " + username);
            System.out.println("Domain   : " + domain);

        } else {
            System.out.println("Invalid Email Address");
        }

        sc.close();
    }
}