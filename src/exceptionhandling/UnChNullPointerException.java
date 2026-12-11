package com.exceptionhandling;

public class UnChNullPointerException {

	public static void main(String[] args) {
		String s1="java";
		System.out.println(s1.length());//4
		
		String s2="null";
		System.out.println(s2.length());//4
		
		try {
		String s3=null;
		///null .(dot) any operation is null
		System.out.println(s3.length());//NPE
		}catch(Exception e) {
			e.printStackTrace();//Name+Description+Location
			//System.out.println(e.toString());//Name+Description
			//System.out.println(e);//Name+Description
			//System.out.println(e.getMessage());//Description
		}
		
		String s4="Vennela";
		System.out.println(s4.charAt(5));//l
	}

}
