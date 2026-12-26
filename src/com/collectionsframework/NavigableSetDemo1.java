package com.collectionsframework;

import java.util.NavigableSet;
import java.util.TreeSet;

public class NavigableSetDemo1 {

	public static void main(String[] args) {
		NavigableSet<Integer> ns=new TreeSet<>();
		ns.add(1500);
		ns.add(1600);
		ns.add(2000);
		ns.add(2500);
		ns.add(300);
		ns.add(600);
		ns.add(800);
		ns.add(1200);
		///Returns the least element in this set greater than or equal to the given element, 
		/// or null if there is no such element.
		System.out.println(ns.ceiling(200));
		///Returns the greatest element in this set less than or equal to the given element, 
		/// or null if there is no such element.
		System.out.println(ns.floor(1300));
		///Returns the least element in this set strictly greater than the given element, 
		/// or null if there is no such element.
		System.out.println(ns.higher(500));
		///Returns the greatest element in this set strictly less than the given element, 
		/// or null if there is no such element.
		System.out.println(ns.lower(500));
		/// reverse order view of the elements contained in this set
		System.out.println(ns.descendingSet());
		///Retrieves and removes the first (lowest) element
		System.out.println(ns.pollFirst());
		///Retrieves and removes the last (highest) element
		System.out.println(ns.pollLast());

		System.out.println(ns);
	}

}
