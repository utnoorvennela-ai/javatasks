package com.javamethods;

//With Return Type+No Parameters
import java.util.Scanner;

public class TypesOfMethods3 {
	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		TypesOfMethods3 t3 = new TypesOfMethods3();
		double result = t3.employeeSalary();
		System.out.println("Employee Salary is:" + result);

	}

	double employeeSalary() {
		System.out.println("Enter Employee Salary:");
		double salary = sc.nextDouble();
		return salary;
	}

}
