package com.java8features;

@FunctionalInterface
interface In1 {
	public abstract void hello();
}

//class TestIn1 implements In1{
//	public void hello() {
//		System.out.println("Hello guys!! Good Morning");
//	}
//}
public class TestJava8Demo1 {

	public static void main(String[] args) {
		In1 i = () -> System.out.println("Hello guys!! Good Morning");
//		In1 i=new TestIn1();

		i.hello();

	}

}
