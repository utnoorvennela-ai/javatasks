package com.collectionsframework;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

public class TestCollectionDemo2 {

	public static void main(String[] args) {
		
		Collection<String> boys=new ArrayList<>();
		
///add():=Ensures that this collection contains the specified element
		boys.add("Rudransh");
		boys.add("Lucky");
		boys.add("Govindh");
		boys.add("Krishna");
		
		Iterator<String> itr=boys.iterator();
		while(itr.hasNext()) {
			System.out.println(itr.next());
		}
		System.out.println("---------");
//		///foreach loop
//		for(String b:boys) {
//			System.out.println(b);
//		}
		
		Collection<String> girls=new ArrayList<>();
		girls.add("Vennela");
		girls.add("Sahasra");
		girls.add("Vedhaswi");
		girls.add("Srivalli");
		
		System.out.println(boys);
		System.out.println(girls);
		
		Collection<Integer> number=new ArrayList<>();
		number.add(100);
		number.add(200);
		number.add(600);
		
///clear():=Removes all of the elements from this collection
		number.clear(); 
		System.out.println(number);
		
		Collection<String> student=new  ArrayList<>();
///addAll():=Adds all of the elements in the specified collection to this collection
		student.addAll(boys);
		student.addAll(girls);
		System.out.println(student);



		



	}

}
