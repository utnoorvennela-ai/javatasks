package com.collectionsframework;

import java.util.Map;
import java.util.WeakHashMap;

class Student{

	@Override
	public String toString() {
		return "Student ";
	}
	@Override
	protected void finalize() throws Throwable{
		System.out.println("finalize called!!");
	}
	
}
//HashMap dominates Garbage Collector
//where as GC dominates WeakHashMap
public class WeakHashMapDemo1 {

	public static void main(String[] args) throws InterruptedException {
		Map<Object, String> map=new WeakHashMap<>();
		Student s1=new Student();
		map.put(s1, "Vennela");
		System.out.println(map);
		
		s1=null;
		Thread.sleep(2000);
		System.gc();
		System.out.println(map);
	}

}
