package oops.encapsulation;

public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Student student = new Student();
		
		student.setId(100);
		student.setName("Neha");
		
		System.out.println("Id is : "+student.getId());
		System.out.println("Name is : "+student.getName());
	}

}
