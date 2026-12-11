package com.librarymanagement.oops;

import java.util.Scanner;

public class LibraryManagement {

	public static void main(String[] args) {
		System.out.println("start using our app!!!!!!!!!!");
		Scanner scanner = new Scanner(System.in);
		LibraryService libraryService = new LibraryServiceImpl();
   boolean status=true;
		while (status) {
			System.out.println("1.Create book");
			System.out.println("2.Update book");
			System.out.println("3.Delete book");
			System.out.println("4.Find by book ID");
			System.out.println("5.display All books");
			System.out.println("6.EXIT");
			System.out.println("Choose any service btw(1-6)");
			int choice = scanner.nextInt();// 1 -6

			switch (choice) {
			case 1: {
				System.out.println("enter book id");
				int bookId = scanner.nextInt();
				System.out.println("enter book name");
				scanner.nextLine();
				String bookName = scanner.nextLine();
				System.out.println("enter book author");
				String author = scanner.nextLine();
				System.out.println("enter price");
				double price = scanner.nextDouble();
				System.out.println("enter published year");
				int publishedYear = scanner.nextInt();
				
				Book book=new  Book(bookId, bookName, author, price, publishedYear);
				libraryService.createBook(book);
				break;

			}
			case 2: {
				System.out.println("enter book id");
				int bookId = scanner.nextInt();
				if(libraryService.bookExists(bookId)) {
					System.out.println("enter book name");
					scanner.nextLine();
					String bookName = scanner.nextLine();
					System.out.println("enter book author");
					String author = scanner.nextLine();
					System.out.println("enter price");
					double price = scanner.nextDouble();
					System.out.println("enter year");
					int publishedYear = scanner.nextInt();
					libraryService.updateBook(bookId, bookName, author, price, publishedYear);
				}
				else {
					System.out.println("Book Id does not exists!!!");
				}
				
               break;
			}
			case 3: {
				System.out.println("enter book id");
				int bookId = scanner.nextInt();
				libraryService.deleteBook(bookId);
				break;
			}
			case 4: {
				System.out.println("enter book id");
				int bookId = scanner.nextInt();
				libraryService.findBookById(bookId);
				break;
			}
			case 5:{
				libraryService.findAllBooks();
				break;
			}
			case 6 :{
				System.out.println("Thanks for coming visit again");
				status=false;
				break;
			}
			default:
				System.out.println("Invalid choice choose again");
                break;
			}
		}
	}

}
