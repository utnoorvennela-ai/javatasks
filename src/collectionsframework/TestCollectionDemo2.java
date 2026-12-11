package com.collectionsframework;

import java.util.ArrayList;
import java.util.Collection;

public class TestCollectionDemo2 {

	public static void main(String[] args) {
		
		Collection<Object> boys=new ArrayList<>();
		boys.add("Rudransh");
		boys.add("Lucky");
		boys.add("Govindh");
		boys.add("Krishna");
		
		Collection<Object> girls=new ArrayList<>();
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
		System.out.println(number);
		
//		Collection<String> student=new  ArrayList<>();
//		student.addAll(boys);
//		student.addAll(girls);
//		//student.addAll(number);
//		System.out.println(student);



		



	}

}
