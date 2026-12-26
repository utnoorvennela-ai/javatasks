package com.collectionsframework;

import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class TestLaptopDemo1 {

    public static void main(String[] args) {

        Laptop l1 = new Laptop("Dell", "Intel Core", 72000.00, 32);
        Laptop l2 = new Laptop("HP", "Intel Core i5", 65000.00, 16);
        Laptop l3 = new Laptop("Lenovo", "Intel Core i7", 80000.00, 16);
        Laptop l4 = new Laptop("Asus", "AMD Ryzen 7", 75000.00, 32);
        Laptop l5 = new Laptop("Acer", "Intel Core i5", 55000.00, 8);
        Laptop l6 = new Laptop("Apple", "M3", 120000.00, 16);

        List<Laptop> laptopList = Arrays.asList(l1, l2, l3, l4, l5, l6);
        Comparator<Laptop> c=new Comparator<Laptop>()
        		{

					@Override
					public int compare(Laptop o1, Laptop o2) {
						if(o1.price<o2.price) {
							return -1;
						}else if(o1.price>o2.price) {
							return 1;
						}else {
							return 0;
						}
					}
        	
        		};

        Collections.sort(laptopList, c);

        for (Laptop l : laptopList) {
            System.out.println(l);
        }
    }
}