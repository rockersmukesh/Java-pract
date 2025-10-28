package com.code.day6;

public class Employee extends Person {
	private int empId;
	private double salary;
		
	public Employee() {
		System.out.println("I am a default constructor of Employee Class");
	}

	public Employee(String name, int age, String gender, int empId, double salary) {
		super(name, age, gender);
		System.out.println("I am a Parameterized constructor of Employee class");
		this.empId = empId;
		this.salary = salary;
	}

	@Override
	public String toString() {
		return super.toString() +"Employee [empId=" + empId + ", salary=" + salary + "]";
	}



	
	
}
