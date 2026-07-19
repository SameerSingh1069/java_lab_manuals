package day10;

class Person {

    String name;
    int age;

    void getPersonDetails(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void displayPersonDetails() {
        System.out.println("Name : " + name);
        System.out.println("Age  : " + age);
    }
}

class Student extends Person {

    String course;

    void getStudentDetails(String course) {
        this.course = course;
    }

    void displayStudentDetails() {
        displayPersonDetails();
        System.out.println("Course : " + course);
    }
}

public class PersonStudent {

    public static void main(String[] args) {

        Student s1 = new Student();

        s1.getPersonDetails("Aman", 19);
        s1.getStudentDetails("B.Tech AI & ML");

        System.out.println("\nStudent Details");
        System.out.println("---------------------");
        s1.displayStudentDetails();
    }
}