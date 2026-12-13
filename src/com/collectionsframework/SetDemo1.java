package com.collectionsframework;

import java.util.HashSet;
import java.util.Set;

public class SetDemo1 {

	public static void main(String[] args) {

		Set<Integer> s = new HashSet<>();
		/// Hashing:=Hashing is a technique used to decide where an element should
		/// be stored.
//      Constructs a new, empty set; 
//		the backing HashMap instance has default initial capacity (16) and load factor (0.75).
		/// HashSet's internal HashMap stores the values in buckets. Hash
		/// Collision:=Java stores both values in the same bucket, using its internal
		/// collision-handling mechanism.
		s.add(10);// 10
		s.add(16);// 0 -->16%16=0
		s.add(33);// 1 -->33%16=1
		s.add(8); // 8 -->8%16=8
		s.add(1); // 1 -->1%16=1
		s.add(5); // 5 -->5%16=5
		s.add(20);// 4 -->20%16=4

		System.out.println(s);
	}

}
