package day12;

abstract class Employee {

    String name;

    Employee(String name) {
        this.name = name;
    }

    abstract double calculateSalary();
}

interface Bonus {

    double getBonus();
}

class Manager extends Employee implements Bonus {

    double salary;

    Manager(String name, double salary) {
        super(name);
        this.salary = salary;
    }

    public double getBonus() {
        return 10000;
    }

    double calculateSalary() {
        return salary + getBonus();
    }

    void display() {
        System.out.println("Name : " + name);
        System.out.println("Total Salary : Rs. "
                + calculateSalary());
    }
}

public class EmployeeManagementSystem {

    public static void main(String[] args) {

        Manager manager =
                new Manager("Rahul", 60000);

        manager.display();
    }
}