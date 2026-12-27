package com.collectionsframework;

import java.util.HashMap;
import java.util.Map;

public class MapDemo2 {

	public static void main(String[] args) {
		Map<String, String> states = new HashMap<>();
		states.put("AP", "Andhra Pradesh");
		/// whenever the key is duplicated,the old value is replaced with new value.
		/// put() returns the previous value, not the newly inserted value.
		states.put("AP", "Amaravathi");

		states.put("TG", "Telangana");
		states.put("KA", "Karnataka");
		states.put("TM", "Tamilnadu");
		states.put("MH", "Maharashtra");
		states.put("GJ", "Gujarat");
		states.put("RJ", "Rajasthan");
		states.put("UP", "Uttar Pradesh");
		states.put("MP", "Madhya Pradesh");
		states.put("AP", "Arunachal Pradesh");
		states.put(null, "Goa");
		states.put("GA", "Goa");
		///Only one null key is allowed.
		/// Multiple null values are allowed.
		states.put("AB", null);
		states.put("CD", null);
		System.out.println(states.put("KL", "Kerala"));// null
		System.out.println(states.put("TG", "Hyderabad"));// Telangana
		System.out.println(states.get("TG"));// Hyderabad
		System.out.println(states.containsKey("KL"));//true
		System.out.println(states.containsValue("Kerala"));//true
		System.out.println(states.keySet());//set-->[]
		System.out.println(states.values());//collection-->[]

		System.out.println(states);
	}

}
