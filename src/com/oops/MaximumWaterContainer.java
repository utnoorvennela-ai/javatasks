
package com.oops;

public class MaximumWaterContainer {

	public static void main(String[] args) {

		int[] arr = { 1, 8, 6, 2, 5, 4, 8, 3, 7 };
		int max = 0;
		for (int i = 0; i < arr.length - 1; i++) {
			for (int j = i + 1; j < arr.length; j++) {
				int height = Math.min(arr[i], arr[j]);
				int width = j - i;
				int water = height * width;
				if (water > max) {
					max = water;
				}
			}
		}

		System.out.println("Maximum Water: " + max);
	}
}
