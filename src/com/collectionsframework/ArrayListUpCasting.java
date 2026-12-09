package com.collectionsframework;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

public class ArrayListUpCasting {

	public static void main(String[] args) {

		Collection<Integer> numbers = new ArrayList<>();
		numbers.add(10);
		numbers.add(20);
		numbers.add(30);
		numbers.add(40);
		numbers.add(50);
		numbers.add(60);
		numbers.add(70);
		numbers.add(80);
		numbers.add(90);

		int evenCount = 0;
		int oddCount = 0;

		Iterator<Integer> itr = numbers.iterator();
		while (itr.hasNext()) {
//			System.out.println(itr.next());
			if(itr.next() % 2 == 0) {//
				evenCount++;
			} else {
				oddCount++;
			}
		}
		// System.out.println(numbers);
		System.out.println("Even numbers Count is : " + evenCount);
		System.out.println("Odd numbers Count is : " + oddCount);
	}

}
