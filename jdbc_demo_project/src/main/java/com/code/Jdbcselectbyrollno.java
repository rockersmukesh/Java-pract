package com.code;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;


public class Jdbcselectbyrollno {

	public static void main(String[] args) throws Exception {
		String url = "jdbc:mysql://localhost:3306/jdbcdemo";
		String username = "root";
		String password = "Mukesh12345@";
		Connection conn =null;
		try {
			conn=DriverManager.getConnection(url, username, password);
			System.out.println(conn);
			Scanner sc=new Scanner(System.in);
			System.out.print("Enter Your Rollno: ");
			int rollNo = sc.nextInt();
			
			String sql= "select * from student where rollno = ?";
			PreparedStatement ps = conn.prepareStatement(sql);
			
			ps.setInt(1, rollNo);
			
			ResultSet rs=ps.executeQuery();
			if(rs.next()) {
				System.out.println("\nStudent Inforamation\n");
				System.out.println("Roll No: "+rs.getInt(1));
				System.out.println("Name: "+rs.getString("stud_name"));
				System.out.println("Adress: "+rs.getString("stud_address"));	
			}
			else {
				System.out.println("No student found with rollno: "+rollNo);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		finally {
			if(conn!=null) {
				conn.close();
			}
		}
		
		
	}

}
