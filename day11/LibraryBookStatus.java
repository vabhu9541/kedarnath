package day11;

import java.util.Scanner;

class Book {

    String bookId;
    String title;
    String author;
    boolean issued = false;

    void readData(Scanner sc) {

        System.out.print("Book ID: ");
        bookId = sc.nextLine();

        System.out.print("Title: ");
        title = sc.nextLine();

        System.out.print("Author: ");
        author = sc.nextLine();
    }

    void issueBook() {

        if (issued)
            System.out.println("Book is already issued.");
        else {
            issued = true;
            System.out.println("Book issued successfully.");
        }
    }

    void returnBook() {

        if (!issued)
            System.out.println("Book is already available.");
        else {
            issued = false;
            System.out.println("Book returned successfully.");
        }
    }

    void displayBook() {

        System.out.println("\nBook ID: " + bookId);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);

        if (issued)
            System.out.println("Book Status: Issued");
        else
            System.out.println("Book Status: Available");
    }
}

public class LibraryBookStatus {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Book book1 = new Book();
        Book book2 = new Book();

        System.out.println("Enter Details of Book 1");
        book1.readData(sc);

        book1.issueBook();
        book1.displayBook();

        book1.returnBook();
        book1.displayBook();

        book1.returnBook();

        System.out.println("\nEnter Details of Book 2");
        sc.nextLine();
        book2.readData(sc);

        book2.issueBook();
        book2.issueBook();
        book2.displayBook();

        sc.close();
    }
}