package com.collectionsframework;

import java.util.ArrayList;
import java.util.List;

public class ArrayListDemo1 {

	public static void main(String[] args) {

		/// Constructs an empty list with an initial capacity of ten.
		List<Integer> al = new ArrayList<>();
		al.add(12);
		al.add(22);
		al.add(43);
		al.add(32);
		al.add(65);

		al.add(14);
		al.add(61);
		al.add(87);
		al.add(39);
		al.add(11);

///		whenever its crossing the current capacity then the capacity will be
/// 	current capacity*3/2 => 10*3/2 =15 or 10 half  is 5,so 10+5 =15
/// 	current capacity*3/2 => 15*3/2 =22 or 15 half  is 7,so 7+15 =22
		al.add(29);
		System.out.println(al);
		System.out.println(al.size());//11
	}

}
