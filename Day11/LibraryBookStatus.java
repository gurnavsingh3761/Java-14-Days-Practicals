package Day11;

import java.util.Scanner;

class Book {

    String bookId;
    String title;
    String author;
    boolean issued;

    
    void assignData(String bookId, String title, String author) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.issued = false;
    }

    
    void issueBook() {
        if (issued) {
            System.out.println("Book is already issued.");
        } else {
            issued = true;
            System.out.println("Book issued successfully.");
        }
    }

   
    void returnBook() {
        if (!issued) {
            System.out.println("Book is already available.");
        } else {
            issued = false;
            System.out.println("Book returned successfully.");
        }
    }

    
    void displayBook() {
        if (issued) {
            System.out.println("Book Status: Issued");
        } else {
            System.out.println("Book Status: Available");
        }
    }
}

public class LibraryBookStatus {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Scanner sc = new Scanner(System.in);

	        Book book = new Book();

	        System.out.print("Book ID: ");
	        String id = sc.nextLine();

	        System.out.print("Title: ");
	        String title = sc.nextLine();

	        System.out.print("Author: ");
	        String author = sc.nextLine();

	        book.assignData(id, title, author);

	        // Issue Book
	        book.issueBook();
	        book.displayBook();

	        // Return Book
	        book.returnBook();
	        book.displayBook();

	        sc.close();

	}

}