package com.exceptionhandling;

public class TryCatchFinally1 {

	public static void main(String[] args) {
		System.out.println("main method started!!");
		System.out.println(hello());
	}
	
	static int hello() {
		try {
			System.out.println("in try");
			//System.exit(0);
			System.out.println(10/0);
			return 111;
		}catch(Exception e) {
			System.out.println("in catch");
			return 222;
		}finally {
			System.out.println("in finally");
			return 333;
		}
	}

}
