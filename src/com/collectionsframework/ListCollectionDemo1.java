package com.collectionsframework;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ListCollectionDemo1 {

	public static void main(String[] args) {

		List<Integer> numbers = new ArrayList<>();
		
		numbers.add(1);
///add():= adding the element to the list
		numbers.add(2);
		numbers.add(3);
		numbers.add(1, 10);
		numbers.add(4, 100);
//		numbers.add(6, 200);///IndexOutOfBoundsException
		numbers.add(3, 300);
		System.out.println(numbers);//1 10 2 300 3 100 
///get(int index):=Returns the element at the specified position in this list.
		System.out.println(numbers.get(5));
		
//		for each loop
		for(int n:numbers) {
			System.out.println(n);
		}
//		for loop using get(int index) method
		for(int i=0;i<numbers.size();i++) {
			System.out.println(numbers.get(i));
			}
//		Iterator 
		Iterator<Integer> itr=numbers.iterator();
		while(itr.hasNext()) {
			System.out.println(itr.next());
		}
	}

}
