package com.java8features;

import java.util.function.Consumer;

public class ConsumerExample {

	public static void main(String[] args) {

		Consumer<String> c = (s) -> System.out.println(s);
		c.accept("Utnoor Vennela");
	}

}
