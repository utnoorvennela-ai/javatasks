package com.java8features;
 
interface In14{
	int div(int a,int b);
}

//class TestIn14 implements In14{
//	public int div(int a,int b) {
//		int r=a/b;
//		return r;
//	};
//}
public class Java8Division {

	public static void main(String[] args) {
		In14 i=(int a,int b) ->{
			int r=a/b;
			return r;
		};
		System.out.println("Division of two numbers:"+i.div(10, 5));
	}

}
