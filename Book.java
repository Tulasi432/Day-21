package com.codegnan.oopexamples;

public class Book {
String title;
String author;
boolean isAvailable;
public Book(String title, String author) {
	super();
	this.title = title;
	this.author = author;
	this.isAvailable = true;
}
//method 
public void borrowBook() {
	if(isAvailable) {
		isAvailable = false;
	System.out.println(title+"Has been borrowed");
	}else {
		System.out.println(title+"is already borrowd.Not available");
	}
}
public  void returnbook() {
	if(!isAvailable) {
		isAvailable=true;
		System.out.println(title+"has been returned");
	}else {
		System.out.println(title+"was not borrowed.cannot return");
	}
}
public void bookDetails() {
	System.out.println("Title:"+title);
	System.out.println("Author:"+author);
	System.out.println("Available:"+isAvailable);
		
}
}

