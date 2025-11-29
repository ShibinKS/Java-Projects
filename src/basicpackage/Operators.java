package basicpackage;

public class Operators {

	public static void main(String[] args) {
		
		System.out.println("Arithmatic Operators");
		int a=20, b=10;
		System.out.println("a+b="+(a+b));
		System.out.println("a-b="+(a-b));
		System.out.println("a/b="+(a/b));
		System.out.println("a%b="+(a%b));
		System.out.println("a*b="+(a*b));
		
		System.out.println("Assignment Operators");
		int c=a;
		System.out.println("c=a"+c);
		System.out.println("a+=b"+(a+=b)); //a=a+b  a=20+10=30
		System.out.println("a-=b"+(a-=b)); //a=a-b  a=30-10=20
		
		System.out.println("Relational Operators");
		System.out.println("a<b="+(a<b));
		System.out.println("a>b="+(a>b));
		System.out.println("a<=b="+(a<=b));
		System.out.println("a>=b="+(a>=b));
		System.out.println("a==b="+(a==b));
		System.out.println("a!=b="+(a!=b));
		
		System.out.println("Logical operator");
		String un="abc";
		String pw="abc123";
		System.out.println((un=="abc")&&(pw=="abc123"));
		System.out.println((un=="abcde")&&(pw=="abc123"));
		System.out.println((un=="abcdee")||(pw=="abc123"));
		System.out.println(!(un=="abc"));
		System.out.println(!(pw=="abc"));
		
		System.out.println("Unary Operator");
		int u=20;
		System.out.println(u++);
		System.out.println(u);
		System.out.println(--u);
		System.out.println(u--);
		System.out.println(u);
		
		
		

	}

}
