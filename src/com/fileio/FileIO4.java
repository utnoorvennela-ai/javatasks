package com.fileio;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class FileIO4 {

	public static void main(String[] args) throws IOException {

		FileWriter fw = new FileWriter("C:\\Users\\user\\Documents//Hello2.txt");
		BufferedWriter bw = new BufferedWriter(fw);

		bw.write(80);
		bw.newLine();
		bw.write('A');
		bw.newLine();
		bw.write('G');
		bw.flush();

		PrintWriter pw = new PrintWriter("C:\\Users\\user\\Documents//Hello3.txt");
		pw.println("Java is simple!!");
		pw.flush();

//		fw.write('A');
//		fw.write('\n');
//		fw.write(69);
//		fw.write('\n');
//		fw.write("Java is simple");
//		fw.flush();
	}

}
