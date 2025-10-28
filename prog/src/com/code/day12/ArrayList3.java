package com.code.day12;

import java.util.ArrayList;

public class ArrayList3 {

	public static void main(String[] args) {
		ArrayList<Employee> emp = new ArrayList<>();
		emp.add(new Employee(1001, "Pratik", 12250));
		Employee e1 = new Employee(1002, "Vicki", 15000);
		emp.add(e1);
		Employee e2 = new Employee(1003, "Ayush", 20000);
		emp.add(e2);
		System.out.println(emp);
		System.out.println("using Enhance for loop: ");
		for (Employee tempEmp : emp) {
			System.out.println("Emp Id: " + tempEmp.getEmpId());
			System.out.println("Emp Name: " + tempEmp.getName());
			System.out.println("Emp Salary: " + tempEmp.getSalary());

		}

	}

}
