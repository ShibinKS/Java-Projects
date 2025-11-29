package basicpackage;

public class checkNum {

	public static void main(String[] args) {
		int a=45;
		int b=23;
		System.out.println((a==b));
		
		int c=20;
		int d=30;
		
		System.out.println("Before swapping a="+c+ " and b="+d);
		
		int e=c;
		c=d;
		d=e;
		System.out.println("After swapping a="+c+ " and b="+d);
		
		int i=20;
		int j=30;
		System.out.println("Before swapping a="+i+"b="+j);
		i=i+j;
		j=i-j;
		i=i-j;
		System.out.println("Before swapping a="+i+"b="+j);
		

	}

}
