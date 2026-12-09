package com.javamethods;

//With Return type+With Parameters
import java.util.Scanner;

public class TypesOfMethods4 {
	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		TypesOfMethods4 t4 = new TypesOfMethods4();
		System.out.println("Enter price:");
		double prc = sc.nextDouble();
		System.out.println("Enter quantity:");
		double qty = sc.nextDouble();
		System.out.println("price is:" + prc);
		System.out.println("quantity is:" + qty);
		double result = t4.shoppingDemo(prc, qty);
		System.out.println("The Final Result : " + result);

	}

	double shoppingDemo(double price, double quantity) {
		return price * quantity;
		// return total;

	}

}
