package oopspkg;

class Shape{
	public void Area() {
		System.out.println("Area of different shapes");
	}
}

class Rectangle extends Shape{

	@Override
	public void Area() {
		
		super.Area();
		int l=10;
		int b=5;
		int aR=l*b;
		System.out.println("Area of Rectangle = "+aR);
	}
	
	
}

class Circle extends Shape{

	@Override
	public void Area() {
		// TODO Auto-generated method stub
		super.Area();
		int r=10;
		double p=3.14;
		double aC=p*r*r;
		System.out.println("Area of Circle = "+aC);
	}
	
}

public class ShapeRecCir {

	public static void main(String[] args) {
		Rectangle ob=new Rectangle();
		ob.Area();
		
		Circle ob2=new Circle();
		ob2.Area();

	}

}
