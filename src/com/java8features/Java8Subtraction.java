package com.java8features;

interface In9{
	public abstract int sub(int i,int j);
}

//class TestIn9 implements In9{
//	public int sub(int i,int j) {
//		int sub=i-j;
//		return sub;
//	};
//}
public class Java8Subtraction  {

	public static void main(String[] args) {
		In9 i2=(int i,int j) ->{
			int sub=i-j;
			return sub;
		};
		System.out.println("subtraction of two numbers:"+i2.sub(20, 18));
	}

}
