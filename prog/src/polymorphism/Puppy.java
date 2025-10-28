package polymorphism;

public class Puppy extends Dog{
	public Puppy() {
		System.out.println("I am Puppy Class");
	}
	public void Weep() {
		System.out.println("Puppy is weeping");
	}
	@Override
	public void Eat() {
		// TODO Auto-generated method stub
		System.out.println("Puppy is Eating");
	}
	@Override
	public void Bark() {
		// TODO Auto-generated method stub
		System.out.println("Puppy is Barking");
	}
	@Override
	public void walk() {
		// TODO Auto-generated method stub
		System.out.println("Puppy is Walking");
	}
}
