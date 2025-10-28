package com.code.day7;

public class Employee extends Person {
	protected int empId;
	protected double salary;

	public Employee() {
		System.out.println("I am a default constructor of Employee Class");
	}

	public Employee(String name, int age, String gender, int empId, double salary) {
		super(name, age, gender);
		System.out.println("I am a Parameterized constructor of Employee class");
		this.empId = empId;
		this.salary = salary;
	}
	
	void calculateSalary() {
		if(salary>15000) {
			System.out.println("10% TDS deducted..");
			salary=salary-(0.1*salary);
		}
		else {
			System.out.println("No TDs deducted");
		}
	}
	@Override
	public String toString() {
		return super.toString() +"Employee [empId=" + empId + ", salary=" + salary + "]";
	}



	
	
}
