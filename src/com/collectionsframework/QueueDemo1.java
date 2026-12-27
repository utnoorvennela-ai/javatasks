package com.collectionsframework;

import java.util.LinkedList;
import java.util.Queue;

public class QueueDemo1 {

	public static void main(String[] args) {
		
		Queue<Integer> q1=new LinkedList<>();
		///IllegalStateException := if the element cannot be added at this time due to capacity restrictions
		q1.add(4);
		q1.add(5);
		q1.add(1);
		q1.add(2);
		q1.add(3);
		System.out.println(q1);
		///remove() removes and returns the head (first element) of the Queue is 4
		System.out.println(q1.remove());
		///remove(Object o) removes the specified element is true(3)
		System.out.println(q1.remove(3));
		///element() returns the head element without removing it is 5
		System.out.println(q1.element());
		System.out.println(q1);//5,1,2
		
	}

}
