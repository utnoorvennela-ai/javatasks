package com.accessmodifiers01;

public class AccessModifiers2 {

	public static void main(String[] args) {
		AccessModifiers1 am1 = new AccessModifiers1();
		System.out.println("main method started from Access Modifiers2");
//If the data is private:we cannot access the date outside of the class
//The field AccessModifiers1.sname is not visible
		System.out.println(am1.sid);
		System.out.println(am1.sname);
		am1.method1();
	}

}
