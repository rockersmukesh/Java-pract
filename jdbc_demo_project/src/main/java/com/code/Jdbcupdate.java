package com.code;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class Jdbcupdate {

	public static void main(String[] args) throws Exception {
		String url = "jdbc:mysql://localhost:3306/jdbcdemo";
		String username = "root";
		String password = "Mukesh12345@";
		Connection conn=null;
		try {
			conn = DriverManager.getConnection(url, username, password);
			
			Scanner sc= new Scanner(System.in);
			System.out.println("Please enter your roll no to update your data: ");
			int rollNo = sc.nextInt();
			
			System.out.println("Please enter your updated name: ");
			sc.nextLine();
			String name = sc.nextLine();
			
			System.out.println("Please enter your updated address");
			String address = sc.nextLine();
			
			String sql = "update student set stud_name = ?, stud_address = ? where rollno = ?";
			PreparedStatement ps = conn.prepareStatement(sql);
			
			ps.setString(1, name);
			ps.setString(2, address);
			ps.setInt(3, rollNo);
			
			int i= ps.executeUpdate();
			if(i>=1)
				System.out.println("Updated successful");
			else
				System.out.println("Failed");
			}
			catch(SQLException e) {
				e.printStackTrace();
			}
			finally {
				if(conn != null)
				conn.close();
			}
	}

}
