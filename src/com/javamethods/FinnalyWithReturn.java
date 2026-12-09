package com.javamethods;

public class FinnalyWithReturn {

	public static void main(String[] args) {
		System.out.println("Exception handling!");
		System.out.println(hello());
	}
		static int hello() {
		try {
			System.out.println("try");
			return 111;
		}catch(Exception e) {
			System.out.println("catch");
			return 222;
		}finally {
			System.out.println("finally");
			return 333;
		
		}
	}
	}

