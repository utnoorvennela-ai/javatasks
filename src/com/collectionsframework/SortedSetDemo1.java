package com.collectionsframework;

import java.util.SortedSet;
import java.util.TreeSet;

public class SortedSetDemo1 {

	public static void main(String[] args) {
		SortedSet<Integer> ss= new TreeSet<>();
		ss.add(16);
		ss.add(4);
		ss.add(76);
		ss.add(33);
		ss.add(5);
		ss.add(28);
		ss.add(1);
		ss.add(96);
		///Returns the first (lowest) element currently in this set.
		System.out.println(ss.first());
		///Returns the last (highest) element currently in this set.
		System.out.println(ss.last());
		///Returns a view of the portion of this set whose elements are strictly less than toElement.
		System.out.println(ss.headSet(33));
///Returns a view of the portion of this set whose elements are greater than or equal to fromElement
		System.out.println(ss.tailSet(16));
		/// fromElement inclusive, to toElement exclusive. 
		System.out.println(ss.subSet(5, 76));
		System.out.println(ss);




	}

}
