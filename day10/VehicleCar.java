package day10;

class Vehicle {

    String brand;
    int year;

    void getVehicleDetails(String brand, int year) {
        this.brand = brand;
        this.year = year;
    }
}

class Car extends Vehicle {

    String model;

    void getCarDetails(String model) {
        this.model = model;
    }

    void displayDetails() {
        System.out.println("Brand : " + brand);
        System.out.println("Year  : " + year);
        System.out.println("Model : " + model);
    }
}

public class VehicleCar {

    public static void main(String[] args) {

        Car car = new Car();

        car.getVehicleDetails("Toyota", 2024);
        car.getCarDetails("Fortuner");

        System.out.println("\nCar Details");
        System.out.println("---------------------");
        car.displayDetails();
    }
}