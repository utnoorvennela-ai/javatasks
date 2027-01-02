package com.java8features;

interface In10{
	int mul(int i,int j);
}

//class TestIn10 implements In10{
//	public int mul(int i,int j) {
//		int result=i*j;
//		return result;
//	}
//}
public class Java8Multiplication {

	public static void main(String[] args) {
		In10 i3=(i,j) ->{
			int result=i*j;
			return result;
		};
		int m=i3.mul(25, 4);
		System.out.println("multiplication of two numbers:"+m);
	}

}
