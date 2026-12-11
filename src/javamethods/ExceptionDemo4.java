package com.javamethods;

import java.util.Scanner;

public class ExceptionDemo4 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Exception handling!!");
		try {
			System.out.println("Enter a number");
			int a=sc.nextInt();
			
			System.out.println("enter b nummber");
			int b=sc.nextInt();
			
			System.out.println("Welcome");
			int c=a/b;
			
			System.out.println("Enter a name: ");
			sc.nextLine();
			String name=sc.nextLine();
			System.out.println(name.charAt(c));
		}catch(Exception e) {
			System.out.println(e.toString());
		}
	}

}
