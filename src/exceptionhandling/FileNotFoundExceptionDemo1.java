package com.exceptionhandling;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class FileNotFoundExceptionDemo1 {

	public static void main(String[] args) throws IOException,InterruptedException {
		File f=new File("C:\\Users\\Chinni\\Documents\\vennela.txt");
		FileReader fr=new FileReader(f);
		
		int i=fr.read();
		
		while(i!=-1) {
			System.out.print((char)i);
			Thread.sleep(400);
			i=fr.read();
		}
	}

}
