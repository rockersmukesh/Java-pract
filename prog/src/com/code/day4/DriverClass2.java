package com.code.day4;

public class DriverClass2 {

	public static void main(String[] args) {
		Person p1=new Person();
		p1.name = "Pranjal";
		p1.age = 25;
		p1.gender = "Female";
		
		Person p2 = new Person();
		p2.name = "Siddharth";
		p2.age = 20;
		p2.gender = "Male";
		
		Person p3 = new Person();
		p3.accept();
		p1.display();
		p2.display();
		p3.display();
	}

}
