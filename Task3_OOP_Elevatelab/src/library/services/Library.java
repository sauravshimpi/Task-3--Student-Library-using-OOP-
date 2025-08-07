package library.services;

import java.awt.print.Book;
import java.util.ArrayList;
import java.util.List;

public class Library {
	
	private List<Book> bk = new ArrayList<>();
	
	
	//adding book
	public void addBook(Book book)
	{
		bk.add(book);
		
	}
	
	//issue Book
	
	public void issueBook(String title) {
	    for (Book book : bk) {
	        if (book.getTitle().equalsIgnoreCase(title)) {
	            if (!book.isIssued()) {
	                book.issue();  // This sets isIssued to true
	                System.out.println("✅ Book issued: " + title);
	                return;
	            } else {
	                System.out.println("❌ Book is already issued.");
	                return;
	            }
	        }
	    }
	    System.out.println("❌ Book not found in the library.");
	}

	//return book
	public void returnBook(String title) {
        for (Book book : bk) {
            if (book.getTitle().equalsIgnoreCase(title)) {
                if (book.isIssued()) {
                    book.returnBook();
                    System.out.println("✅ Book returned: " + title);
                    return;
                } else {
                    System.out.println("❌ Book was not issued.");
                    return;
                }
            }
        }
        System.out.println("❌ Book not found in the library.");
    }
	
	
	 // Method to display all books
    public void showBooks() {
        System.out.println("📚 Available Books in Library:");
        for (Book book : bk) {
            System.out.println("- " + book.getTitle() + " by " + book.getAuthor() + 
                               " [" + (book.isIssued() ? "Issued" : "Available") + "]");
        }
    }
}
	

}
