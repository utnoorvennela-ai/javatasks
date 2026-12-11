package com.exceptionhandling;

import java.util.Scanner;

public class UnChStringIndexOutOfBoundsException {

	public static void main(String[] args) {
		try {
			Scanner sc=new Scanner(System.in);
			System.out.println("Enter a number");
			int a =sc.nextInt();
			
			System.out.println("Enter b number");
			int b=sc.nextInt();
			
			System.out.println("Welcome");
			int c=a/b;
			
			System.out.println("Enter a name");
			sc.nextLine();
			String name=sc.nextLine();
			System.out.println(name.charAt(c));
		}catch(ArithmeticException ae) {
			System.out.println("This is a AE");
		}catch(StringIndexOutOfBoundsException se) {
			System.out.println("This is a SE");
			System.out.println(se.toString());
		}
	}

}
