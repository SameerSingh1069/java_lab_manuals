package day14;

import java.util.Scanner;

class Book {

    int bookId;
    String title;
    String author;

    void getBookDetails(Scanner sc) {

        System.out.print("Enter Book ID: ");
        bookId = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Book Title: ");
        title = sc.nextLine();

        System.out.print("Enter Author Name: ");
        author = sc.nextLine();
    }

    void displayBookDetails() {

        System.out.println("\nBook Details");
        System.out.println("--------------------");
        System.out.println("Book ID : " + bookId);
        System.out.println("Title   : " + title);
        System.out.println("Author  : " + author);
    }
}

public class LibraryBookManagementSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Book book = new Book();

        book.getBookDetails(sc);
        book.displayBookDetails();

        sc.close();
    }
}