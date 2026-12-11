package com.javamethods;

//No Return Type+With Parameters
import java.util.Scanner;

public class TypesOfMethods2 {
	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		TypesOfMethods2 t2 = new TypesOfMethods2();
		System.out.println("Enter Mobile Name:");
		String Mname = sc.next();
		System.out.println("Enter Mobile Price:");
		double Mprice = sc.nextDouble();
		t2.displayMobile(Mname, Mprice);

	}

	void displayMobile(String name, double price) {
		System.out.println("Mobile Name is:" + name);
		System.out.println("mobile Price is:" + price);
	}

}
