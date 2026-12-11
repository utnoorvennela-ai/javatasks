package com.collectionsframework;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class ListCollectionDemo4 {

	public static void main(String[] args) {

		List<String> names = new ArrayList<>();
		names.add("vennela");
		names.add("Lahari");
		names.add("nandhini");
		names.add("abhigna");
		names.add("rasagna");
		names.add("sree");
		names.add("prasanna");

		System.out.println(names);

		/// fromIndex inclusive and toIndex exclusive.
		List<String> subNames = names.subList(3, 6);
		System.out.println(subNames);// abhigna,rasagna,sree
		subNames.add("madhu");// it can be added from last to 2nd position

		System.out.println(subNames);
		names.sort(Comparator.naturalOrder());
		System.out.println(names);// prints natural order

		names.sort(Comparator.reverseOrder());
		System.out.println(names);// prints reverse order
	}

}
