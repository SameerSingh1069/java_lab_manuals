package day9;

class Employee {

    int id;
    String name;
    String department;
    double salary;

    // Constructor
    Employee(int id, String name,
             String department, double salary) {

        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    void display() {

        System.out.println("\nEmployee Details");
        System.out.println("--------------------");
        System.out.println("ID         : " + id);
        System.out.println("Name       : " + name);
        System.out.println("Department : " + department);
        System.out.println("Salary     : Rs. " + salary);
    }
}

public class EmployeeInformation {

    public static void main(String[] args) {

        Employee emp1 =
                new Employee(101,
                        "Rahul",
                        "Software",
                        65000);

        emp1.display();
    }
}