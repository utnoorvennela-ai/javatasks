package com.exceptionhandling;

import java.util.Scanner;

public class UnChInputMismatchException {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Exception Handling!!");
		try {
			System.out.println("Enter a number");
			int a=sc.nextInt();
			System.out.println("This is a try bolck");
		}catch(Exception e) {
			System.out.println("This is catch block");
			e.printStackTrace();
		}
	}

}
