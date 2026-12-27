package com.collectionsframework;

import java.util.LinkedList;
import java.util.Queue;

public class QueueDemo2 {

	public static void main(String[] args) {
		
		Queue<Integer> q1=new LinkedList<>();
		///Inserts the specified element into this queue
		q1.offer(6);
		q1.offer(9);
		q1.offer(5);
		q1.offer(4);
		q1.offer(1);
		q1.offer(2);
		///Retrieves and removes the head of this queue
		System.out.println(q1.poll());
		System.out.println(q1);
		///Retrieves, but does not remove, the head of this queue
		System.out.println(q1.peek());
	}

}
