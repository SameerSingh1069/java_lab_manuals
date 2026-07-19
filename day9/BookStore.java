package day9;

class Book {

    String title;
    String author;
    double price;

    // Constructor
    Book(String t, String a, double p) {
        title = t;
        author = a;
        price = p;
    }

    void display() {
        System.out.println("\nBook Details");
        System.out.println("--------------------");
        System.out.println("Title  : " + title);
        System.out.println("Author : " + author);
        System.out.println("Price  : Rs. " + price);
    }
}

public class BookStore {

    public static void main(String[] args) {

        Book b1 = new Book("Atomic Habits",
                "James Clear", 499);

        b1.display();
    }
}