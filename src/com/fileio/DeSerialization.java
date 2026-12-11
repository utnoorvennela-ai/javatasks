package com.fileio;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

public class DeSerialization {

	public static void main(String[] args) throws ClassNotFoundException, IOException {

		System.out.println("DeSerialization in FileIo !!");
		
		File f = new File("C:\\Users\\user\\Documents\\Employee.ser");
		FileInputStream fis = new FileInputStream(f);
		ObjectInputStream ois = new ObjectInputStream(fis);
		Employee emp1 = (Employee) ois.readObject();
		System.out.println(emp1.username);
		System.out.println(emp1.password);

	}

}
