package basicpackage;

public class FirstProject {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Hiii");
		System.out.println("First Project");
		System.out.println("Shibin");
		System.out.println("BCA");
		FirstProject ob=new FirstProject();
		ob.add();
		ob.div();
		ob.mul();
		ob.sub();
		
		

	}
	
	public void add() {
		int a=10,b=20,c;
		c=a+b;
		System.out.println(c);
	}
	
	public void mul() {
		int a=20,b=2,c;
		c=a*b;
		System.out.println(c);
	}
	
	public void div() {
		int a=20,b=2,c;
		int d=a/b;
		System.out.println(d);
	}
	
	public void sub() {
		int a=20,b=10,c;
		int e=a-b;
		System.out.println(e);
	}

}
