package com.fileio;

import java.io.File;
import java.io.IOException;

public class FileIO2 {

	public static void main(String[] args) throws IOException {

		System.out.println("main method started!!");
		File f = new File("C:\\Users\\Chinni\\Documents\\test.txt");

		System.out.println(f.getAbsolutePath());
		System.out.println(f.getCanonicalPath());
		System.out.println(f.getAbsoluteFile());
		System.out.println(f.getCanonicalFile());
		/// used to find the available space
		System.out.println(f.getFreeSpace());
		/// used to find the total space
		System.out.println(f.getTotalSpace());

		if (!f.exists()) {
			f.createNewFile();
			System.out.println("File created!!");
		} else {
			System.out.println("This file is already existed!!");
		}
	}

}
