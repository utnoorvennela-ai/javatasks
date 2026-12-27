package com.collectionsframework;

import java.util.IdentityHashMap;
import java.util.Map;

//HashMap  internally working based on equals method to check the values.
///IdentityHashMap internally working based on == operator to check the values.
public class IdentityHahMapDemo1 {

	public static void main(String[] args) {
		
//		String s1="Java";
//		String s2="Java";
		
		String s1=new String("Java");
		String s2=new String("Java");
		Map<String, String> map1=new IdentityHashMap<>();
		map1.put(s1, "is simple");
		map1.put(s2, "is very simple");
		System.out.println(map1);
	}

}
