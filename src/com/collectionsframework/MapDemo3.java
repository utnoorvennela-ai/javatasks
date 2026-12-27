package com.collectionsframework;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Scanner;
import java.util.Set;

//WAP to print the character count from a given string--? 
//Ex:= Java
//j=1,a=2,v=1
public class MapDemo3 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a String");
		String str=sc.nextLine();
		Map<Character,Integer> map=new HashMap<>();
		char[] ch=str.toCharArray();
		for(char c:ch) {
			if(map.containsKey(c)) {
				map.put(c, map.get(c)+1);
			}else {
				map.put(c, 1);
			}
		}
		
		///- { } represents the Map, key=value represents each entry separated by commas.
//		System.out.println(map);
		///entrySet() returns all key-value pairs on a separate line.
		Set<Entry<Character,Integer>> entries=map.entrySet();
		for(Entry<Character,Integer> entry:entries) {
			System.out.println(entry.getKey()+ "-" +entry.getValue());
		}
	}

}
