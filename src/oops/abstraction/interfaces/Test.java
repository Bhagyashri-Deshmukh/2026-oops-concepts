package oops.abstraction.interfaces;

public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Animal animal;
		
		animal = new Dog();
		animal.sound();
		
		animal = new Cat();
		animal.sound();
	}

}
