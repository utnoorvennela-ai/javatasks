package com.collectionsframework;

import java.util.ArrayList;
import java.util.Collection;

public class TestCollectionDemo3 {

	public static void main(String[] args) {
		
		Collection<String> fruits=new ArrayList<>();
		fruits.add("Mango");
		fruits.add("Banana");
		fruits.add("Grapes");
		fruits.add("Orange");
		fruits.add("Apple");
		
///size():=Returns the number of elements in this collection.		
		System.out.println(fruits.size());
		
///contains():=Returns true if this collection contains the specified element.
		System.out.println(fruits.contains("Orange"));
		
///containsAll():=Returns true if this collection contains all of the elements in the specified collection.		
		System.out.println(fruits.containsAll(fruits));
		System.out.println(fruits);
		
		Collection<String> vegetables=new ArrayList<>();
		vegetables.add("Tomato");
		vegetables.add("Brinjal");
		vegetables.add("Potato");
		vegetables.add("Onion");
		vegetables.add("Carrot");
		vegetables.add("Banana");
		
///retainsAll():=Retains only the elements in this collection that are contained in the specified collection.
		System.out.println(fruits.retainAll(vegetables));
		System.out.println(fruits);
		vegetables.remove("Carrot");

///remove():=Removes a single instance of the specified element from this collection, if it is present
		//fruits.remove("Grapes");
///removeAll():=Removes all of this collection's elements that are also contained in the specified collection		
		//fruits.removeAll(vegetables);
		System.out.println(vegetables);

		
	}

}
