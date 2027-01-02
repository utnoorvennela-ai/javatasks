package com.java8features;

interface In12{
	void check(int n1,int n2);
}

//class TestIn12 implements In12{
//	public void check(int n1,int n2) {
//		if(n1>n2) {
//			System.out.println(n1+ " is greater number than");
//		}else {
//			System.out.println(n2+ " is Greater number ");
//		}
//	};
//}
public class FindGreaterNumber {

	public static void main(String[] args) {
		In12 i=(n1, n2)-> {
			if(n1>n2) {
				System.out.println(n1+ " is greater number than");
			}else {
				System.out.println(n2+ " is Greater number ");
			}
		};
		i.check(1234, 5678);
	}

}
