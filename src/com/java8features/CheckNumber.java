package com.java8features;

interface In15{
	void check(int n);
}

//class TestIn15 implements In15{
//	public void check(int n) {
//		if(n>0) {
//			System.out.println(n+" is positive number");
//		}else if(n<0) {
//			System.out.println(n+" is Negative number");
//		}else {
//			System.out.println("Zero");
//		}
//	};
//}
public class CheckNumber {

	public static void main(String[] args) {
		In15 i=( n) ->{
			if(n>0) {
				System.out.println(n+" is positive number");
			}else if(n<0) {
				System.out.println(n+" is Negative number");
			}else {
				System.out.println("Zero");
			}
		};
		i.check(9);
	}

}
