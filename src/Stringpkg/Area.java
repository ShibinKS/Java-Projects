package Stringpkg;

public class Area {

	public static void main(String[] args) {
		
	Area ob=new Area();
	
	ob.sArea();
	
	int recRes=ob.aRec(10, 2);
	System.out.println("Area of Rectangle ="+recRes);
	
	System.out.println("Area of Triangle = "+ob.tArea());
	
	ob.cArea(50);
	
	
		}
	//Method without return type and arguments
	
	public void sArea() 
	{
		int a=2;
		int A=2;
		int r=a*A;
		System.out.println("Area of square = " +r);

	}
	
	//Method with return type and arguments
	
	public int aRec(int l, int b) {
		int r=l*b;
		return r;
	}
	
	//Method with return type and without arguments
	
	public double tArea() {
		double b=5.2;
		double h=3;
		return 0.5*b*h;
	}
	
	//Method without return type and with arguments
	
	public void cArea(double r) {
		double res=3.14*r*r;
		System.out.println("Area of Circle = "+res);
	}

}
