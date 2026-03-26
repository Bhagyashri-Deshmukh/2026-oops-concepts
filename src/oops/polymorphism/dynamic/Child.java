package oops.polymorphism.dynamic;

public class Child extends Parent{

	@Override
	public void property() {
		System.out.println("This is Child property!");
	}
	
	public static void common() {
		System.out.println("This is common method in Child!");
	}
}
