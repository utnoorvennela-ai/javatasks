package com.javamethods;

public class ExceptionDemo1 {

	public static void main(String[] args) {
		System.out.println("Exception handling!!");
		try {
			System.out.println("try block");
			System.out.println(10/0);
		}catch(Exception e) {
			System.out.println(e.toString());
		}//catch(ArithmeticException ae) {
//			System.out.println(ae.toString());
//		}
	}

}
