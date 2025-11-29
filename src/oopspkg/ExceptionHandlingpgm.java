package oopspkg;

public class ExceptionHandlingpgm {

	public static void main(String[] args) {
		try {
			int a=20;
			int b=0;
			double c=a/b;
			System.out.println(c);
		}
		catch(Exception e) {
			System.out.println(e.getMessage());
		}

	}

}
