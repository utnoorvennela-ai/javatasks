package com.exceptionhandling;

import java.io.File;
import java.io.IOException;

public class ChIOException {

	public static void main(String[] args) throws IOException {
		System.out.println("Checked Exceptions!!");
		File f=new File("C:\\Users\\Chinni\\Documents\\vennela.txt");
		
		boolean status=f.createNewFile();
		
		if(status)
			System.out.println("File has been created!!");
		else
			System.out.println("Something went wrong!!");
	}

}
