package com.librarymanagement.oops;

public class LibraryServiceImpl implements LibraryService {

	Book[] books = new Book[2];
	int count = 0;

	@Override
	public void createBook(Book book) {
		if (count < books.length) {
			books[count] = book;
			count++;
			System.out.println("Book added successfully");
		} else {
			System.out.println("Sorry library is full go for another!!!!!!!!!1");
			return;
		}
	}

	@Override
	public void updateBook(int bookId, String bookName, String author, double price, int publishedYear) {
		System.out.println("request for updating book!!!!");

		for (int i = 0; i < count; i++) {
			if (bookId == books[i].getBookId()) {
				Book book = books[i];
				book.setBookName(bookName);
				book.setAuthor(author);
				book.setPrice(price);
				book.setPublishedYear(publishedYear);
				System.out.println("book updated successully");
				return;
			}
		}

	}


@Override
public void deleteBook(int bookId) {
    boolean flag = false;
    for (int i = 0; i < count; i++) {
        if (bookId == books[i].getBookId()) {
            System.out.println("Request for deleting book!");
            for (int j = i; j < count - 1; j++) {
                books[j] = books[j + 1];
            }
            books[count - 1] = null;
            count--;
            flag = true;
            System.out.println("Book deleted successfully!");
            break;
        }
    }

    if (!flag) {
        System.out.println("The book with given ID does not exist");
    }
}

	
	@Override
	public void findBookById(int bookId) {
		System.out.println("===================================");
		System.out.println("request for finding a book by id");
		boolean flag = false;
		for (int i = 0; i < count; i++) {
			if (bookId == books[i].getBookId()) {
				books[i].displayBook();
				flag = true;
				return;
			}
		}
		if (!flag) {
			System.out.println(" book not found please provide valid bookID");
		}

		System.out.println("===================================");
	}

	@Override
	public void findAllBooks() {
		System.out.println("===================================");

		System.out.println("request for diaplay all books");
		for (int i = 0; i < count; i++) {
			Book book = books[i];
			book.displayBook();
		}
		System.out.println("===================================");

	}

	@Override
	public boolean bookExists(int bookId) {
		for(int i=0;i<count;i++) {
			if(bookId==books[i].getBookId()) {
				return true;
			}
		}
		return false;
	}

}
