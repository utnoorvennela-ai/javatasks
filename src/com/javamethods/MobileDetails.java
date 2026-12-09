package com.javamethods;

import java.util.Scanner;

// no return type+ with parameters
public class MobileDetails {

	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		System.out.println("main method started");
		MobileDetails md1 = new MobileDetails();
		System.out.println("Enter Mobile brand:");
		String brand = sc.next();
		System.out.println("Enter Mobile model:");
		String model = sc.next();
		System.out.println("Enter price:");
		double price = sc.nextDouble();
		System.out.println("Enter Mobile Ram:");
		String RAM = sc.next();
		System.out.println("Enter Laptop software name:");
		String softwareName = sc.next();
		System.out.println("Enter Laptop version:");
		String version = sc.next();
		System.out.println("Enter User Id:");
		int userId = sc.nextInt();
		System.out.println("Enter User Name:");
		String userName = sc.next();

		md1.getMobile_Brand_Model_Info(brand, model);
		md1.getMobile_Price_RAM(price, RAM);
		md1.getLaptopDetails(softwareName, version);
		md1.getUserDetails(userId, userName);
		System.out.println("main method started");

	}

//   Print Mobile Brand and Model
	void getMobile_Brand_Model_Info(String brand, String model) {
		System.out.println("Mobile Information");
		System.out.println("Enter mobile brand  :" + brand);
		System.out.println("Enter mobile model  :" + model);

	}

//  Print Mobile Price and RAM
	void getMobile_Price_RAM(double price, String RAM) {
		System.out.println("Enter mobile price:" + price);
		System.out.println("Enter mobile RAM:" + RAM);
	}

// Print Software Name and Version
	void getLaptopDetails(String softwareName, String version) {
		System.out.println("Enter laptop software name:" + softwareName);
		System.out.println("Enter laptop version:" + version);

	}

// Print User ID and Username
	void getUserDetails(int userId, String userName) {
		System.out.println("enter user id:" + userId);
		System.out.println("enter user name:" + userName);

	}

}
