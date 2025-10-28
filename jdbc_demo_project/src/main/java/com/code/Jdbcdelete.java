package com.code;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class Jdbcdelete {

	public static void main(String[] args) throws Exception {
		String url = "jdbc:mysql://localhost:3306/jdbcdemo";
		String user = "root";
		String password = "Mukesh12345@";
		Connection conn = null;
		
		try {
			conn = DriverManager.getConnection(url, user, password);
			Scanner sc = new Scanner(System.in);
			System.out.println("Enter rollno: ");
			int rollNo=sc.nextInt();
				
			String sql= "delete from student where rollno = ?";
			PreparedStatement ps = conn.prepareStatement(sql);
			
			ps.setInt(1, rollNo);
			int i = ps.executeUpdate();
			if(i>=1) {
				System.out.println("Student deleted successfully with rollno: "+rollNo);
			}
			else {
				System.out.println("No Student Found with rollno: "+rollNo);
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
