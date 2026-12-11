package com.collectionsframework;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public class ListCollectionDemo3 {

	public static void main(String[] args) {
		
		List<String> names=new ArrayList<>();
		names.add("vennela");
		names.add("Lahari");
		names.add("nandhini");
		names.add("abhigna");
		names.add("rasagna");
		names.add("sree");
		names.add("prasanna");
		
		names.add(1, "vedha");
		System.out.println(names);
		
		names.remove("vennela");
		System.out.println(names);
		System.out.println("--------");
		
		Iterator<String> itr=names.iterator();
		while(itr.hasNext()) {
			System.out.println(itr.next());
		}
		System.out.println("************");
		
///Mirror Image(Reverse order)
		ListIterator<String> litr=names.listIterator();
		while(litr.hasNext()) {
			System.out.println(litr.next());
		}
		System.out.println("-------");
		while(litr.hasPrevious()) {
		System.out.println(litr.previous());
		}

	}

}
