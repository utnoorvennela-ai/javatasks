package com.accessmodifiers01;

/// If we use private for a class we will get a CE like below
//CE:Illegal modifier for the class AccessModifiers1; 
//only public, abstract & final are permitted

interface TestInterface {
	/// we cannot use private for a interface
//only public, abstract & final are permitted
}

public class AccessModifiers1 {
	int sid = 1;
	String sname = "Vennela";

	public void method1() {
		System.out.println("method1 called");
	}

	public static void main(String[] args) {
		AccessModifiers1 am1 = new AccessModifiers1();
		System.out.println("main method started from Access Modifiers1");
		System.out.println(am1.sid);
		System.out.println(am1.sname);
		am1.method1();
		
	}

	/// A class inside another class is called "Inner class".
	private class TestInnnerClass {
		/// private is used for inner classes

	}
}
