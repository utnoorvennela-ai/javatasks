package com.collectionsframework;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

public class TestCollectionDemo4 {

	public static void main(String[] args) {
		
		Collection<Integer> numbers1=new ArrayList<>();
		numbers1.add(10);
		numbers1.add(20);
		numbers1.add(30);
		numbers1.add(40);
		System.out.println(numbers1);
		
		Collection<Integer> numbers2=new ArrayList<>();
		numbers2.add(10);
		numbers2.add(20);
		numbers2.add(30);
		numbers2.add(40);
		System.out.println(numbers2);
///equals():=Compares the specified object with this collection for equality.
		System.out.println(numbers1.equals(numbers2));
	

	Collection<Character> c1=new ArrayList<>();
	c1.add('A');//31*1+65=96
	c1.add('B');//31*96+66=3042
	System.out.println(c1.hashCode());
	
	Collection<Character> c2=new ArrayList<>();
	c2.add('a');//31*1+97=128
	c2.add('b');//31*128+98=4066
	System.out.println(c2.hashCode());
///hashCode():=Returns the hash code value for this collection.

	Collection<String> names=new ArrayList<>();
///isEmpty():=Returns true if this collection contains no elements.
	names.add("Spring Boot");
	if(names.isEmpty()) {
		names.add("java");
		names.add("react");
	}
	System.out.println("---------");
	System.out.println(names);

}
}
