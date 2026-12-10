package com.javamethods;

public class ExceptionDemo3 {

	public static void main(String[] args) {
		System.out.println("Exception handling!!");
		int arr[]=new int[3];
		try {
		arr[0]=10;
		arr[1]=20;
		arr[2]=30;
		arr[3]=40;
		}catch(Exception e) {
			System.out.println(e.toString());
		}
		for(int a:arr) {
			System.out.println(a);
		}
	}

}
