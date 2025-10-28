package com.code.day5;

public class main1 {
	public static void main(String[] args) {
		Person p = new Person();
//		p.accept();
//		System.out.println(p);
		
		Person1 p1 = new Person1("Mukesh",19,"Male");
		p1.setName("Mukesh");
		p1.setAge(19);
		p1.setGender("Male");
		System.out.println(p1);
		
	}
}
