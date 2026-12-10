package com.javamethods;

import java.util.Scanner;
//with return type+ no parameters
public class Calculations {

	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		System.out.println("main method started:");

		Calculations c1 = new Calculations();
		int square = c1.square();
		System.out.println("enter square of 2 numbers: " + square);
		double cube = c1.cube();
		System.out.println("enter the numbers:  " + cube);
		double areaOfCircle = c1.areaOfCircle();
		System.out.println("Area of Circle: " + areaOfCircle);
		double areaOfRectangle = c1.areaOfRectangle();
		System.out.println("Area of Rectangle:" + areaOfRectangle);
		double areaOfTriangle = c1.areaOfTriangle();
		System.out.println("Area of Triangle:" + areaOfTriangle);
		double perimeterOfRectangle = c1.perimeterOfRectangle();
		System.out.println("Perimeter of Rectangle:" + perimeterOfRectangle);
		double getCircumference = c1.getCircumference();
		System.out.println("getCircumference:" + getCircumference);
		double simpleInterest = c1.simpleInterest();
		System.out.println("simpleInterest:" + simpleInterest);
		double compoundInterest = c1.compoundInterest();
		System.out.println("compoundInterest:" + compoundInterest);
		double percentage = c1.percentage();
		System.out.println("percentage:" + percentage);
		System.out.println("main method ended:");

	}

	int square() {
		System.out.println("enter number:");
		int number = sc.nextInt();
		return number * number;
	}

	double cube() {
		System.out.println("enter numbers:");
		double number1 = sc.nextDouble();
		return number1 * number1 * number1;
	}

	double areaOfCircle() {
		System.out.println("enter numbers:");
		double radius = sc.nextDouble();
		return Math.PI * radius * radius;
	}

	double areaOfRectangle() {
		System.out.println("enter length:");
		double length = sc.nextDouble();
		System.out.println("enter breadth:");
		double breadth = sc.nextDouble();
		return length * breadth;
	}

	double areaOfTriangle() {
		System.out.println("enter base:");
		double base = sc.nextDouble();
		System.out.println("enter height:");
		double height = sc.nextDouble();
		return 0.5 * base * height;
	}

	double perimeterOfRectangle() {
		System.out.println("enter length:");
		double length = sc.nextDouble();
		System.out.println("enter width:");
		double width = sc.nextDouble();
		return 2 * (length + width);
	}

	double getCircumference() {
		System.out.println("enter radius:");
		double radius = sc.nextDouble();
		return 2 * Math.PI * radius;
	}

	double simpleInterest() {
		System.out.println("enter principal:");
		double principal = sc.nextDouble();
		System.out.println("enter rate of interest:");
		double rate = sc.nextDouble();
		System.out.println("enter time:");
		double time = sc.nextDouble();
		return (principal * rate * time) / 100;
	}

	double compoundInterest() {
		System.out.println("enter principal:");
		int principal = sc.nextInt();
		System.out.println("enter rate of interest:");
		int rate = sc.nextInt();
		System.out.println("enter time:");
		int time = sc.nextInt();
		int totalAmount = principal * (1 + (rate / 100)) ^ time;
		return totalAmount;
	}

	double percentage() {
		System.out.println("enter obtained  value:");
		int obtainedValue = sc.nextInt();
		System.out.println("enter actual value:");
		int actualValue = sc.nextInt();
		return (obtainedValue + actualValue) / 100;
	}

}
