package com.code.day7;

public class PartTimeEmployee extends Employee {
	int workinghour;
	double hourlypay;
	
	public PartTimeEmployee() {
		System.out.println("I am a default constructor of Part time Employee class");
	}

	public PartTimeEmployee(String name, int age, String gender, int empId) {
		super(name, age, gender, empId, 0.0);
		System.out.println("I am a Parameterized constructor of Part Time Employee class");
	}
	
	void calculateSalary(int workinghour,double hourlypay) {
		System.out.println("Calculate salary from part time employee");
		this.workinghour=workinghour;
		this.hourlypay=hourlypay;
		salary = workinghour*hourlypay;
	}

	@Override
	public String toString() {
		return super.toString()+ "PartTimeEmployee [workinghour=" + workinghour + ", hourlypay=" + hourlypay + "]";
	}
	
}
