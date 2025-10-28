package main;

import java.sql.Connection;

import java.sql.SQLException;
import java.util.Scanner;

import connection.DbConnect;
import dao.EmployeeDao;
import dao.EmployeeDaocls;
import entity.Employee;

public class InsertMain {

	public static void main(String[] args) {
		String empName,empEmail,empPhno,empAddress,empDepartment;
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter Your Name: ");
		empName = sc.nextLine();
		System.out.print("Enter Your Email: ");
		empEmail = sc.nextLine();
		System.out.print("Enter Your Phoneno: ");
		empPhno = sc.nextLine();
		System.out.print("Enter Your Address: ");
		empAddress = sc.nextLine();
		System.out.print("Enter Your Department ");
		empDepartment = sc.nextLine();
		
		Employee employee = new Employee(empName, empEmail, empPhno, empAddress, empDepartment);
		
		Connection conn = DbConnect.getConnection();
		EmployeeDao employeeDao = new EmployeeDaocls(conn);
		
		try {
			int result =  employeeDao.insertEmp(employee);
			if(result>0) {
				System.out.println("inserted successfully");
			}
			else {
				System.out.println("Something bad happen on server...");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		finally {
			try {
				conn.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
		sc.close();
	}
}
