package oops.abstraction.abstractClass;

public class Rectangle extends Shape{

	private double width;
	private double length;
	
	public Rectangle(double width, double length) {
		this.width= width;
		this.length=length;
	}

	@Override
	public double area() {
		// TODO Auto-generated method stub
		return width*length;
	}
}
