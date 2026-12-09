package com.fileio;

import java.io.File;
import java.io.IOException;

public class FileIO1 {

	public static void main(String[] args) throws IOException {
		
		System.out.println("main method started!");
		File f=new File("C:\\Users\\user\\Documents//Hello.txt");
		
///createNewFile():=Atomically creates a new, empty file named by this abstract pathname.	
	
		boolean status=f.createNewFile();
		
		System.out.println(f.canExecute());
		System.out.println(f.canRead());
		System.out.println(f.canWrite());
		if(status) {
			System.out.println("file has been created successfully");
		}else {
			System.out.println("Something went wrong");
		}
		f.delete();
		System.out.println("main method ended");
	}

}
