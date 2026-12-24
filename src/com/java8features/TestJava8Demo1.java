package com.java8features;

@FunctionalInterface
interface In1 {
	public abstract void hello();
}

public class TestJava8Demo1 {

	public static void main(String[] args) {
		In1 i = () -> System.out.println("Hello guys!! Good Morning");

		i.hello();

	}

}
