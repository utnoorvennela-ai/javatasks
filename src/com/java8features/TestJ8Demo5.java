package com.java8features;

@FunctionalInterface
interface In5{
	void welcome();
}

@FunctionalInterface
interface In6 extends In5{
	
}
public class TestJ8Demo5 {

	public static void main(String[] args) {
		System.out.println("main method started");
		In6 i=()-> {
			System.out.println("welcome!!");
		};
		i.welcome();
		
	}

}
