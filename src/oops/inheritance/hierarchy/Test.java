package oops.inheritance.hierarchy;

public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Parent parent;
		
		parent = new ChildOne();
		parent.common();
		//parent.childOne();
		
		ChildOne chone = new ChildOne();
		chone.childOne();
		
		System.out.println("==============================================");
		
		parent = new ChildTwo();
		parent.common();
	}

}
