package com.java8features;
interface In13{
	void display();
}

//class TestIn13 implements In13{
//	public void display() {
//		System.out.println("My name is Vennela");
//	}
//}
public class NamePrint {

	public static void main(String[] args) {
		In13 i=()->System.out.println("My name is Vennela");
		i.display();
	}

}
