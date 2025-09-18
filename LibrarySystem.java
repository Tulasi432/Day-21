package com.codegnan.oopexamples;

public class LibrarySystem {
public static void main(String[]args) {
	

		
			Book book1=new Book("Java Programming","James Gosling");
			Book book2=new Book("Python","Guido van rusian");
			System.out.println("Initial Book Information");
			book1.bookDetails();
			System.out.println("Borrowing Operations");
			book1.borrowBook();
			System.out.println("Return Operations");
			book1.returnbook();
			System.out.println("Updated information of the Book");
			book1.bookDetails();
			
			System.out.println("Initial Book Information");
			book2.bookDetails();
			System.out.println("Borrowing Operations");
			book2.borrowBook();
			System.out.println("Return Operations");
			book2.returnbook();
			System.out.println("Updated information of the Book");
			book2.bookDetails();
		}

	
  
}

