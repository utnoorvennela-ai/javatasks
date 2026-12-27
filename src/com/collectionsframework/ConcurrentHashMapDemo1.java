package com.collectionsframework;

import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public class ConcurrentHashMapDemo1 {

	public static void main(String[] args) {
		
		Map<String, String> states=new ConcurrentHashMap<>();
		states.put("TG", "Telangana");
		states.put("KA", "Karnataka");
		states.put("TM", "Tamilnadu");
		states.put("MH", "Maharashtra");
		states.put("GJ", "Gujarat");
		
		Set<Entry<String, String>> entries = states.entrySet();
		for(Entry<String, String> entry:entries) {
			System.out.println(entry.getKey()+ " " +entry.getValue());
			states.put("AP","Andhrapradesh");
		}
	}

}
