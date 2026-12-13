package com.collectionsframework;

import java.util.HashMap;
import java.util.Map;

public class MapDemo1 {

	public static void main(String[] args) {

		Map<Integer, String> map = new HashMap<>();
		map.put(7, "MSD");
		map.put(18, "Virat");
		map.put(45, "Rohit");
		map.put(8, "Jadeja");
		map.put(7, "MSD");
		map.put(77, "Gill");


		System.out.println(map);
	}

}
