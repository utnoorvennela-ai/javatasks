package com.collectionsframework;

import java.util.HashSet;
import java.util.Set;

public class SetDemo3 {

	public static void main(String[] args) {
		
		Employee e1=new Employee(101,"Kavya",50000.00);
		Employee e2=new Employee(102,"Sindhu",40000.00);
		Employee e3=new Employee(103,"Varsha",55000.00);
		Employee e4=new Employee(101,"Kavya",50000.00);
		Employee e5=new Employee(102,"Sindhu",40000.00);

		Set<Employee> s=new HashSet<>();
		s.add(e1);
		s.add(e2);
		s.add(e3);
		s.add(e4);
		s.add(e5);
		System.out.println(s);
	}

}
