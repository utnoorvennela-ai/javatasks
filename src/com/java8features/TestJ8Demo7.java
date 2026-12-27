package com.java8features;

class Test1{
	void method1() {
		System.out.println("method1 called!!");
	}
}

interface In7{
	void show();
}
public class TestJ8Demo7 {

	public static void main(String[] args) {
		
		Test1 t=new Test1(){
			@Override
			void method1() {
				System.out.println("Overrided method1 called!!");
			}
		};
		//Anonymous inner class implements In7
		In7 i=new In7() {
			@Override
			public void show() {
				System.out.println("show method called!");
			}
		};
		//lambda expressions
		In7 i1=()-> System.out.println("show method called!");
		i1.show();

		i.show();
		Test1 t1=new Test1() ;
		t1.method1();
		
		t.method1();
	}

}
