package com.exceptionhandling;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class ClassNotFoundExceptionDemo1 {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		Connection con=null;
		Statement st=null;
		ResultSet rs=null;
		try {
//		step1: load the driver class
		Class.forName("com.mysql.cj.jdbc.Driver");
		
//		step2: Establish the connection
///		getConnection():=Attempts to establish a connection to the given database URL.
///     Connection:=A connection (session) with a specific database. 
/// SQL statements are executed and results are returned within the context of a connection.
		con=DriverManager.getConnection("jdbc:mysql://localhost:3306/batch76", "root", "Vardhan@123");
		
//		step3:craete Statement
///	     CreateStatement():=Creates a Statement object for sending SQL statements to the database.
///		Statement:=The object used for executing a static SQL statement and returning the results it produces.
		st=con.createStatement();
		
		String sql="select * from voters";
		rs=st.executeQuery(sql);
		
		while(rs.next()) {
			System.out.println(rs.getInt(1)+ ":" +rs.getString(2)+ ":" +rs.getInt(3)+ ":" +rs.getString(4));
			System.out.println("================");
		}
		}finally {
			con.close();
			st.close();
			rs.close();
		}
	}

}
