package com.collectionsframework;

import java.util.ArrayList;
import java.util.List;

public class ListCollectionDemo2 {

	public static void main(String[] args) {
		
		List<Integer> numbers = new ArrayList<>();
		numbers.add(1);
		numbers.add(3);
		numbers.add(4);
		numbers.add(5);
		numbers.add(6);
		
		numbers.add(1,2);
///		Replaces the element at the specified position in this list with the specified element
		numbers.set(3, 30);//1 2 3 30 5 6 (4 is not come)because 4th index is set with 30
///		there are two remove methods 1 is expecting index and 2 is expecting object
/// 	if we send a numbers its consider as a index
		//numbers.remove(6);//IndexOutOfBoundsException (6th index is not there)
		numbers.remove(numbers.indexOf(6));//here 6th index goes to before index i.e., 5th index,so 6 will be removed
		System.out.println(numbers);


	}

}
