package day10;

class Employee {

    String name;
    double salary;

    void getEmployeeDetails(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }
}

class PermanentEmployee extends Employee {

    double bonus;

    void setBonus(double bonus) {
        this.bonus = bonus;
    }

    void displayDetails() {

        System.out.println("Employee Name : " + name);
        System.out.println("Salary        : Rs. " + salary);
        System.out.println("Bonus         : Rs. " + bonus);
        System.out.println("Total Salary  : Rs. " + (salary + bonus));
    }
}

public class EmployeeSalaryManagement {

    public static void main(String[] args) {

        PermanentEmployee emp = new PermanentEmployee();

        emp.getEmployeeDetails("Rohit", 50000);
        emp.setBonus(10000);

        System.out.println("\nEmployee Details");
        System.out.println("---------------------");
        emp.displayDetails();
    }
}