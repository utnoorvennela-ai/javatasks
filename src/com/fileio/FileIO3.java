package com.fileio;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class FileIO3 {

	public static void main(String[] args) throws IOException, InterruptedException {
		System.out.println("main method started");
		File f = new File("C:\\Users\\user\\Documents//Hello1.txt");

		FileReader fr = new FileReader(f);
		try (BufferedReader br = new BufferedReader(fr)) {

			String line = br.readLine();

			while (line != null) {
				System.out.println(line);
				line = br.readLine();
			}
		}

//		int i=fr.read();
//		while(i!=-1) {
//			System.out.print((char)i);
//			Thread.sleep(100);
//			i=fr.read();
//		}
	}
}
