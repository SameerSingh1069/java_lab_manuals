package day8;

import java.util.Scanner;

class Phone {

    String brand;
    String model;
    int storage;
    double price;

    void getPhoneDetails() {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Brand Name: ");
        brand = sc.nextLine();

        System.out.print("Enter Model Name: ");
        model = sc.nextLine();

        System.out.print("Enter Storage (GB): ");
        storage = sc.nextInt();

        System.out.print("Enter Price: ");
        price = sc.nextDouble();
    }

    void displayPhoneDetails() {

        System.out.println("\nMobile Details");
        System.out.println("-----------------------");
        System.out.println("Brand   : " + brand);
        System.out.println("Model   : " + model);
        System.out.println("Storage : " + storage + " GB");
        System.out.println("Price   : Rs. " + price);
    }
}

public class MobilePhone {

    public static void main(String[] args) {

        Phone phone = new Phone();

        phone.getPhoneDetails();
        phone.displayPhoneDetails();
    }
}