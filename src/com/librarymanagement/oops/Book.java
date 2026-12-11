package com.librarymanagement.oops;

public class Book {
	private int bookId;
	private String bookName;
	private String author;
	private double price;
	private int publishedYear;
	
	public void displayBook() {
		System.out.println("Book[bookId=" +bookId+",bookName=" +bookName+ ",author=" +author+",price=" +price+",publishedyear=" +publishedYear+"]");
	}
	public Book() {
		
	}
	
	public Book(int bookId,String bookName,String author,double price,int publishedYear) {
		this.bookId=bookId;
		this.bookName=bookName;
		this.author=author;
		this.price=price;
		this.publishedYear=publishedYear;
	}
	
	public void setBookId(int bookId) {
		 this.bookId=bookId;
	}
	
	public int getBookId() {
		return bookId;
	}
	
	public void setBookName(String bookName) {
		this.bookName=bookName;
	}
	public String getBookName() {
		return bookName;
	}
	
	public void setAuthor(String author) {
		this.author=author;
	}
	public String getAuthor() {
		return author;
	}
	
	public void setPrice(double price) {
		this.price=price;
	}
	public double getprice() {
		return price;
	}
	
	public void setPublishedYear(int publishedYear) {
		this.publishedYear=publishedYear;
	}
	public int getPublishedYear() {
		return publishedYear;
	}
}
