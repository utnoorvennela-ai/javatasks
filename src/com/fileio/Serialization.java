package com.fileio;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;

class Employee implements Serializable{
	
	private static final long serialVersionUID = 1L;
	String username = "vennela";
	transient String password = "vennela@11";
}

public class Serialization {

	public static void main(String[] args) throws IOException {
		System.out.println("Serialization in FileIo !!");
		Employee emp=new Employee();
		
		File f = new File("C:\\Users\\user\\Documents\\Employee.ser");
		FileOutputStream fos=new FileOutputStream(f);
		try (ObjectOutputStream oos=new ObjectOutputStream(fos)){
		oos.writeObject(emp);
		}
	}

}
