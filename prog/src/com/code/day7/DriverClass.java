package com.code.day7;
//Mutilevel inhetitance
public class DriverClass {

	public static void main(String[] args) {
		Employee emp1 = new Employee("Mukesh", 19, "Male", 1, 20000);
		emp1.calculateSalary();
		System.out.println(emp1);

		PartTimeEmployee pt1 = new PartTimeEmployee("Bidi", 33, "Male", 34889);
		pt1.calculateSalary(300, 20);
		System.out.println(pt1);

//		Puppy pup=new Puppy();
//		pup.Weep();
//		pup.Bark();
//		pup.Eat();
//		pup.walk();
	}
}