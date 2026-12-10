package com.exceptionhandling;

public class NestedTryCatch {

	public static void main(String[] args) {
		System.out.println("main method started");
		
		try {
			System.out.println("in try-1");
			System.out.println(10/2);
			try {
				System.out.println("in try-2");
				System.out.println(10/2);
				String s1="Vennela";
				System.out.println(s1.length());
			}catch(ArithmeticException e) {
				System.out.println("in catch-2");
			}
		}catch(Exception e) {
			System.out.println("in catch-1");
			System.out.println(10/0);
			try {
				System.out.println("in try-3");
			}catch(Exception e1) {
				System.out.println("in catch-3");
			}
		}finally {
			System.out.println("in finally");
			try {
				System.out.println("in try-4");
			}catch(Exception e) {
				System.out.println("in catch-4");
			}
		}
		System.out.println("main method ended");
	}

}
