package com.librarymanagement;

public interface LibraryService {
	void createBook(Book b);
	void updateBook(int bookId,String bookName,String author,double price,int publishedYear);
	void deleteBook(int bookId);
	void findBookById(int bookId);
	void findAllBooks();
}
