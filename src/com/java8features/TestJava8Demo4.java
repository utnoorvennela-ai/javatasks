package com.java8features;

interface In4 {
	int sqrt(int i);
}

public class TestJava8Demo4 {

	public static void main(String[] args) {
		In4 i = (a) -> {
			int mul = a * a;
			return mul;
		};
		System.out.println(i.sqrt(20));
	}

}
