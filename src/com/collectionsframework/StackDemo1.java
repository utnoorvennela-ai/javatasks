package com.collectionsframework;

import java.util.Stack;

public class StackDemo1 {

//	stack is working based on LIFO:= Last in First out
	public static void main(String[] args) {

		Stack<String> books = new Stack<>();

		books.push("Java");
		books.push("Spring");
		books.push("SQL");
		books.push("JDBC");
		books.push("OOPS");

		/// whenever we calling the pop() or Peek() without a list of books, it throw an
		/// error like "EmptyStackException"

//Removes the object at the top of this stack and 
//		returns that object as the value of this function.
		System.out.println(books.pop());// remove oops

//Looks at the object at the top of this stack without removing it from the stack.		
		System.out.println(books.peek());// jdbc

		if (books.empty()) {
			books.push("Servlets");
		} else {
			books.push("Html");
		}

		System.out.println(books.search("Spring"));// 4 whenever the book is not there it show -1.
		System.out.println(books);
	}
}
