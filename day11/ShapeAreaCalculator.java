package day11;

class Shape {

    // Area of a square
    double area(double side) {
        return side * side;
    }

    // Area of a rectangle
    double area(double length, double breadth) {
        return length * breadth;
    }

    // Area of a circle
    double area(int radius) {
        return 3.14 * radius * radius;
    }
}

public class ShapeAreaCalculator {

    public static void main(String[] args) {

        Shape s = new Shape();

        System.out.println("Area of Square : " + s.area(5.0));

        System.out.println("Area of Rectangle : " +
                s.area(5.0, 4.0));

        System.out.println("Area of Circle : " +
                s.area(7));
    }
}