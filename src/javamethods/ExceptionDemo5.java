package com.javamethods;

public class ExceptionDemo5 {

	public static void main(String[] args) {
		System.out.println("Exception Handling!!");
		try {
			String s1="java";
			System.out.println(s1.length());
			
			String s2=null;
			System.out.println(s2.length());
			
			String s3="null";
			System.out.println(s3.length());
			
			String s4="vennela";
			System.out.println(s4.length());
		}catch(Exception e) {
			System.out.println(e.toString());
		}
	}

}
