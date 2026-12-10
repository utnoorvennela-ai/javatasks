package com.javamethods;

import java.util.Scanner;
// with return type+ no parameters
public class billsDetails {
	
	int price;
	int taxAmount;
	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		System.out.println("main method started:");
		billsDetails b1 = new billsDetails();
		int taxAmount = b1.taxAmount();
		System.out.println("enter taxAmount:" + taxAmount);
		int finalPrice = b1.finalPrice();
		System.out.println("enter final Amount: " + finalPrice);

		System.out.println("main method ended:");

	}

	int taxAmount() {
		System.out.println("enter the price :");
		int price = sc.nextInt();
		System.out.println("enter the tax percentage :");
		int taxPercent = sc.nextInt();
		taxAmount = (price * taxPercent) / 100;
		return taxAmount;
	}

	int finalPrice() {
		int finalPrice = price + taxAmount;
		return price + taxAmount;
	}
}
