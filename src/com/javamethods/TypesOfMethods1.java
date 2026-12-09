package com.javamethods;

//No Return Type+No Parameters
import java.util.Scanner;

public class TypesOfMethods1 {
	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		TypesOfMethods1 t1 = new TypesOfMethods1();

		t1.displayStudent();
	}

	void displayStudent() {
		System.out.println("Enter student name:");
		String name = sc.nextLine();
		System.out.println("Enter student age:");
		int age = sc.nextInt();
		System.out.println("Enter student name is:" + name);
		System.out.println("Enter student age is:" + age);

	}

}
