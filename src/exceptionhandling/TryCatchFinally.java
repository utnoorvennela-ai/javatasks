package com.exceptionhandling;

public class TryCatchFinally {

	public static void main(String[] args) {
		System.out.println("main method started!!");
		try {
			System.out.println("This is try block");
			//System.out.println(10/0);//AE
			System.out.println(10.3/0.0);//infinity
			System.out.println(0/0);//AE
			System.out.println(10.5/0);//infinity
			System.out.println(0.0/0.0);//NaN
		}catch(Exception e) {
			System.out.println("This is catch block");
			System.out.println(e.toString());
		}
		finally {
			System.out.println("This is finally block");
		}
		System.out.println("main method ended!!");
	}

}
