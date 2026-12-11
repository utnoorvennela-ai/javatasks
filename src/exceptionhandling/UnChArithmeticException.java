package com.exceptionhandling;

import java.util.Scanner;

public class UnChArithmeticException {

	public static void main(String[] args) {
		System.out.println("Exception Handling!!");
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter a number:");
		int a=sc.nextInt();
		
		System.out.println("Enter another number:");
		int b=sc.nextInt();
		
		try {
			System.out.println("This is a try block");
		System.out.println(a/b);
		}catch(Exception e) {
			System.out.println("This is a catch block");
			e.printStackTrace();
		}
		System.out.println("Hii Everyone");
		System.out.println("Good Morning!!");
	}

}
