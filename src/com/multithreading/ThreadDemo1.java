package com.multithreading;

public class ThreadDemo1 extends Thread{

	public static void main(String[] args) {
		System.out.println(Thread.currentThread());
		
		System.out.println("main method started");
		ThreadDemo1 t1=new ThreadDemo1();
		t1.run();
		for(int i=0;i<=10;i++) {
			System.out.println("run:" +i);
		}
	}
	@Override
	public void run() {
		System.out.println("hello");
		for(int i=0;i<=10;i++) {
			System.out.println("run:" +i);
		}
	}

}
