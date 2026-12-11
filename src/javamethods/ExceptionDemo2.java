package com.javamethods;

import java.util.Scanner;

public class ExceptionDemo2 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Exception handling!!");
		try {
			System.out.println("Enter a number");
			int a=sc.nextInt();
		}catch(Exception e) {
			System.out.println(e.toString());
		}
	}

}
