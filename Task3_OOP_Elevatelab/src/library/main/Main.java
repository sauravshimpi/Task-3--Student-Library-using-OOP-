package library.main;

import java.awt.print.Book;

import library.services.Library;

public class Main {
	public static void main(String[] args) {
		Library lib = new Library();
		
		lib.addBook(new Book());
		lib.addBook(new Book());
		
		lib.showBooks();
		
		
		lib.issueBook("Java Basic");
		lib.returnBook("java Basic");
		
		lib.showBooks();
	}

}
