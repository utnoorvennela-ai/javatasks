package com.collectionsframework;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class TestMobile {

	public static void main(String[] args) {
		
		List<Integer> l1=Arrays.asList(6,3,7,9,1,3,4);
		Collections.sort(l1);
		System.out.println(l1);
		Mobile m1 = new Mobile("OnePlus", "9R", 40000.00);
		Mobile m2 = new Mobile("Samsung", "S24", 75000.00);
		Mobile m3 = new Mobile("Apple", "iPhone 15", 80000.00);
		Mobile m4 = new Mobile("Vivo", "V30", 35000.00);
		Mobile m5 = new Mobile("Oppo", "Reno 11", 30000.00);
		Mobile m6 = new Mobile("Realme", "GT 6", 45000.00);
		
	List<Mobile> mobileList=Arrays.asList(m1,m2,m3,m4,m5,m6);
	Collections.sort(mobileList);
	for(Mobile m:mobileList) {
		System.out.println(m);
	}
	}

}
