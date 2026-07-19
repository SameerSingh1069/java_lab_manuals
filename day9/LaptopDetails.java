package day9;

class Laptop {

    String brand;
    int ram;
    double price;

    // Constructor 1
    Laptop() {
        brand = "HP";
        ram = 8;
        price = 50000;
    }

    // Constructor 2
    Laptop(String brand, int ram, double price) {
        this.brand = brand;
        this.ram = ram;
        this.price = price;
    }

    void display() {
        System.out.println("\nLaptop Details");
        System.out.println("--------------------");
        System.out.println("Brand : " + brand);
        System.out.println("RAM   : " + ram + " GB");
        System.out.println("Price : Rs. " + price);
    }
}

public class LaptopDetails {

    public static void main(String[] args) {

        Laptop laptop1 = new Laptop();

        Laptop laptop2 =
                new Laptop("Dell", 16, 75000);

        laptop1.display();
        laptop2.display();
    }
}