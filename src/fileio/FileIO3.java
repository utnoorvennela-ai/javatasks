package com.fileio;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class FileIO3 {

	public static void main(String[] args) throws IOException {
		System.out.println("main method started");
		File f=new File("C:\\Users\\Chinni\\Documents\\Hello.excel");
		
		FileReader fr=new FileReader(f);
		int i=fr.read();
		while(i!=-1) {
			System.out.println(i);
			i=fr.read();
		}
	}

}
