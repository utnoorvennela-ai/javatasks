package com.exceptionhandling;

import java.util.Scanner;

public class ExceptionDemo1 {

	public static void main(String[] args) throws AmayakException {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter age:");
		int age = sc.nextInt();

		if (age > 18) {
			System.out.println("Your eligible for voting!!");
		} else {
			throw new AmayakException("Your age is not matched!!");
		}
	}

}
