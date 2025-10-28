package com.code.day6;
//single inheritance 
public class DriverClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Employee emp1 = new Employee("Mukesh",19,"Male",1,20000.00);
		
		Employee emp2 = new Employee();
		System.out.println(emp1);
		
		Person p1=new Person();
		p1.accept();
		System.out.println(p1);
	}

}
