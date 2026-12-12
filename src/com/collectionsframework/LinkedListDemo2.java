package com.collectionsframework;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class LinkedListDemo2 {

	public static void main(String[] args) {
//		List<Integer> li = new ArrayList<>();//fail-fast
//		because it throws an exception like "ConcurrentModificationException"

		List<Integer> li = new CopyOnWriteArrayList<>();// fail-safe
//		because it does not throw any error.
		li.add(10);
		li.add(20);
		li.add(30);
		li.add(40);
		li.add(50);

		Iterator<Integer> itr = li.iterator();
		while (itr.hasNext()) {
			System.out.println(itr.next());
			li.add(60);
			/// ConcurrentModificationException:= this exception will occurs when a list
			/// modified (ex:adding element 60) while it is being iterated using an Iterator
			/// or for-each loop.

		}
		System.out.println(li);
	}

}
