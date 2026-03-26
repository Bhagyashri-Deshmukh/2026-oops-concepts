package oops.abstraction.abstractClass;

public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Shape shape;
		
		shape = new Circle(5);
		double circleArea = shape.area();
		System.out.println("Area of circle is : "+circleArea);
		
		shape= new Rectangle(5, 6);
		double rectangleArea = shape.area();
		System.out.println("Area of rectangle is : "+rectangleArea);
	}

}
