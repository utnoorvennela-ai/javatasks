package com.java8features;

interface In11{
	void check(int n);
}

//class TestIn11 implements In11{
//	public void check(int n) {
//		if(n%2==0) {
//			System.out.println("Even number");
//		}else {
//			System.out.println("Odd number");
//		}
//	};
//}
public class CheckEvenorOdd {

	public static void main(String[] args) {
		In11 i=( n) ->{
			if(n%2==0) {
				System.out.println("Even number");
			}else {
				System.out.println("Odd number");
			}
		};
		System.out.println("The given number is:");
		i.check(23);
	}

}
