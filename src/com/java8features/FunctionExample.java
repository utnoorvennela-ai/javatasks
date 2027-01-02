package com.java8features;

import java.util.function.Function;

public class FunctionExample {

	public static void main(String[] args) {

		Function<String, Integer> f = (s) -> s.length();
		System.out.println(f.apply("Utnoor Ganga Vennela"));

		Function<Integer, Integer> f1 = i -> i * i;
		System.out.println("mul of two number:" + f1.apply(10));

		Function<Integer, String> f2 = i -> Integer.toString(i);
		System.out.println(f2.apply(123) + (123));

		Function<String, String> f3 = s -> s.toLowerCase();
		System.out.println(f3.apply("VeNNela"));

		Function<String, String> f4 = s -> s.toUpperCase();
		System.out.println(f4.apply("VeNNela"));
	}

}
