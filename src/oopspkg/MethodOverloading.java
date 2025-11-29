package oopspkg;

public class MethodOverloading {
	
	public void add() {
		int a=10;
		int b=20;
		int c=a+b;
		System.out.println(c);
	}
	
	public void add(int a, int b) {
		int c=a+b;
		System.out.println(c);
	}
	
	public void add(int a, double b) {
		double c=a+b;
		System.out.println(c);
	}
	
	public void add(int a, int b, double c) {
		double d=a+b+c;
		System.out.println(d);
	}

	public static void main(String[] args) {
		
		MethodOverloading ob=new MethodOverloading();
		ob.add();
		ob.add(50, 50);
		ob.add(50, 40.5);
		ob.add(50, 50, 10.5);

	}

}
