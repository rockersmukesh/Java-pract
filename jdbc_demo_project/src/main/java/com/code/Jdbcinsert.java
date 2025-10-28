package com.code;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class Jdbcinsert {

	public static void main(String[] args) {
		// Step1 : Load the driver class
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");

			// Step2 : obtain connection
			String url = "jdbc:mysql://localhost:3306/jdbcdemo";
			String userName = "root";
			String Password = "Mukesh12345@";
			Connection conn = DriverManager.getConnection(url, userName, Password);
//			System.out.println(conn);
			
//			Step3 :  Create SQL statement
			PreparedStatement ps = conn.prepareStatement("insert into student values (?,?,?)");
			
			int rollNo;
			String studentName, studentAddress;
			Scanner sc=new Scanner(System.in);
			
			System.out.println("Enter Your Rollno: ");
			rollNo = sc.nextInt();
			System.out.println("Enter Your Name: ");
			sc.nextLine();
			studentName=sc.nextLine();
			System.out.println("Emter Your Address");
			studentAddress = sc.nextLine();
			
			ps.setInt(1, rollNo);
			ps.setString(2, studentName);
			ps.setString(3, studentAddress);
			
			//Step4 : Execute your SQL query
			int i = ps.executeUpdate();
			if(i>0) {
				System.out.println("Inserted successfully");
			}
			else {
				System.out.println();
			}
			
			//Step%  : close connection
			conn.close();
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
