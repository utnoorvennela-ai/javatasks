package com.fileio;

import java.io.File;
import java.io.IOException;

public class FileIO2 {

	public static void main(String[] args) throws IOException {
		
		System.out.println("main method started!!");
		File f=new File("C:\\Users\\Chinni\\Documents\\Hello1.excel");
		
		System.out.println(f.getAbsolutePath());
		System.out.println(f.getCanonicalPath());
		System.out.println(f.getAbsoluteFile());
		System.out.println(f.getCanonicalFile());
		
		System.out.println(f.getFreeSpace());
		System.out.println(f.getTotalSpace());
		System.out.println(f.getUsableSpace());
		
		if(!f.exists()) {
			f.createNewFile();
			System.out.println("File created!!");
		}else {
			System.out.println("This file is already existed!!");
		}
	}

}
