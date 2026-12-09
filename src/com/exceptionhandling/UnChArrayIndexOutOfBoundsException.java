package com.exceptionhandling;

public class UnChArrayIndexOutOfBoundsException {

	public static void main(String[] args) {
		System.out.println("Handling the Array Index Out of Bounds Exception");
		int arr[]=new int[4];
		try {
		arr[0]=10;
		arr[1]=20;
		arr[2]=30;
		arr[3]=40;
		arr[4]=60;
		}catch(Exception e) {
			System.out.println(e.toString());
		}
		for(int a:arr) {
			System.out.println(a);
		}

	}

}
