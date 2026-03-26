package oops.polymorphism.dynamic;

public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Parent p = new Parent();
		p.property();
		p.common();
		
		Parent p1 = new Child();
		p1.property();
		p1.common();
		
		Child c = new Child();
		c.common();
	}

}
