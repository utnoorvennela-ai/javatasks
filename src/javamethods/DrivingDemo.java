package com.javamethods;

import java.util.Scanner;

// with return type+no parameters
public class DrivingDemo {
	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		DrivingDemo d1 = new DrivingDemo();
		d1.isEligibleForDrivingLicense();
		d1.isEligibleForBikeRental();
		d1.isFuelLow();
		d1.isEligibleForCarRental();
		d1.isSpeedLimitExceeded();
	}

	boolean isEligibleForDrivingLicense() {
		System.out.println("Enter your age:");
		int age = sc.nextInt();

		if (age >= 18) {
			System.out.println("Eligible for Driving License:");
			return true;
		} else {
			System.out.println("Is not Eligible for Driving License:");
			return false;
		}

	}

	boolean isEligibleForBikeRental() {
		System.out.println("Enter your age:");
		int age = sc.nextInt();

		if (age >= 20) {
			System.out.println("Eligible for bike rental:");
			return true;
		} else {
			System.out.println("Is not Eligible for bike rental:");
			return false;
		}
	}

	boolean isEligibleForCarRental() {
		System.out.println("Enter your age:");
		int age = sc.nextInt();

		if (age >= 22) {
			System.out.println("Eligible for car rental:");
			return true;
		} else {
			System.out.println("Is not Eligible for car rental:");
			return false;
		}

	}

	boolean isSpeedLimitExceeded() {
		System.out.println("Enter your speed:");
		int speed = sc.nextInt();

		if (speed > 65) {
			System.out.println("Speed Limit Exceeded:");
			return true;
		} else {
			System.out.println("Speed Limit is not Exceeded:");
			return false;
		}

	}

	boolean isFuelLow() {
		System.out.println("Enter fuel percentage:");
		int fuel = sc.nextInt();

		if (fuel < 25) {
			System.out.println("fuel is low:");
			return true;
		} else {
			System.out.println("fuel is sufficient:");
			return false;
		}

	}

}
