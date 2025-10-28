package code.day9.lamda_exp;

public class MainClass {

	public static void main(String[] args) {
		/*HelloClass obj1=new HelloClass();
		obj1.sayHello();
		
		HelloClass obj2=new HelloClass(){
		public void sayHello() {
			System.out.println("hello from main program annonymous class");
		};
		obj2.sayHello();*/
		Hello obj3=()-> System.out.println("Hello from lambda expression");
		obj3.sayHello();
	}
}
