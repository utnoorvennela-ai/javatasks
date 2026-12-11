package com.collectionsframework;

import java.util.Enumeration;
import java.util.Vector;

public class VectorDemo1 {

	public static void main(String[] args) {

		Vector<Integer> v = new Vector<>();
		v.addElement(10);
		v.addElement(43);
		v.addElement(65);
		v.addElement(23);
		v.addElement(87);
		v.addElement(67);
		v.addElement(54);

		Enumeration<Integer> en = v.elements();
		while (en.hasMoreElements()) {
			System.out.println(en.nextElement());
		}

//		for (Integer i : v) {
//			System.out.println(i);
//		}
		System.out.println(v);

	}

}
