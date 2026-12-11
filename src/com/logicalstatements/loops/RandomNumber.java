package com.logicalstatements.loops;

import java.util.Random;

public class RandomNumber {

	public static void main(String[] args) {

		Random r = new Random();
		for (int i = 1; i <= 10; i++) {
			int num = r.nextInt(100);
			System.out.println(num);
		}
	}

}
