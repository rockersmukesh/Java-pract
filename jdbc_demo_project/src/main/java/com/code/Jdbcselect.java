package com.code;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class Jdbcselect {

	public static void main(String[] args) {
		try {
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		String url = "jdbc:mysql://localhost:3306/jdbcdemo";
		String userName = "root";
		String Password = "Mukesh12345@";
		Connection conn = DriverManager.getConnection(url, userName, Password);
//		System.out.println(conn);
		
//		Step3 :  Create SQL statement
		PreparedStatement ps = conn.prepareStatement("select * from student");
		
		
		//Step4 : Execute your SQL query
		ResultSet rs = ps.executeQuery();
	//	System.out.println(rs);
		
		while(rs.next()) {
			System.out.println("\nStudent Info\n");
			System.out.println("Roll No: "+rs.getInt(1));
			System.out.println("Name: "+rs.getString(2));
			System.out.println("Address: "+rs.getString(3));
		}
//		Step5  : close connection
		conn.close();
		}
		catch (Exception e) {
		e.printStackTrace();
	}
	}

}
