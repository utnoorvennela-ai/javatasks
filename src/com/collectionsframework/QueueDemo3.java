package com.collectionsframework;

import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.Queue;

public class QueueDemo3 {

	public static void main(String[] args) {
		
		Queue<Integer> q=new PriorityQueue(Comparator.reverseOrder());
		q.offer(4);
		q.offer(3);
		q.offer(2);
		q.offer(1);
		System.out.println(q);
	}

}
