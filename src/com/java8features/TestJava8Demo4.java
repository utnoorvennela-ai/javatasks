package com.java8features;

interface In4 {
	int sqrt(int i);
}

public class TestJava8Demo4 {

	public static void main(String[] args) {
		/// with return
//		In4 i = (a) -> {
//			int mul = a * a;
//			return mul;
//		};
		In4 i = a -> a * a;/// without return
		System.out.println(i.sqrt(20));
	}

}
