package Stringpkg;

public class MethodWithoutRT {

	public static void main(String[] args) {
		MethodWithoutRT ob=new MethodWithoutRT();
		ob.add();
		
		int subans=ob.sub(100, 50);
		System.out.println(subans);
		
		System.out.println(ob.mul());
		
		ob.div(100, 2);

	}
	//Method without return type and arguments
	
	public void add()
	{
		int a=10;
		int b=20;
		int c=a+b;
		System.out.println(c);
	}
	
	//Method with return type and arguments
	
	public int sub(int a, int b)
	{
		int c=a-b;
		return c;
	}
	
	//Method with return type and without arguments
	
	public int mul()
	{
		int m1=5;
		int m2=5;
		return m1*m2;
	}
	
	//Method without return type and with arguments
	
	public void div(double a, double b)
	{
		double c=a/b;
		System.out.println(c);
	}
	

}
