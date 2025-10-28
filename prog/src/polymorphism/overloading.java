package polymorphism;

public class overloading {
	static void addNumber(int n1,int n2) {
		System.out.println("Addition of 2 numbers: "+ (n1 + n2));
	}
	static void addnumber(int n1,int n2,int n3) {
		System.out.println("Addition of 3 numbers: "+ (n1+n2+n3));
	}
	static void addnumber(double n1,double n2) {
		System.out.println("Addition of floating numbers: "+(n1+n2));
	}
}
