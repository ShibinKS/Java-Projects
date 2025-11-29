package basicpackage;

public class SwitchCalc {

	public static void main(String[] args) {
		int a=20;
		int b=2;
		int c=1;
		switch(c) {
		case 1:System.out.println("a+b = "+(a+b));
		break;
		case 2:System.out.println("a-b = "+(a-b));
		break;
		case 3:System.out.println("a*b = "+(a*b));
		break;
		case 4:System.out.println("a/b = "+(a/b));
		break;
		default:System.out.println("Invalid");
		}
		
		String d="div";
		switch(d) {
		case "add":System.out.println("a+b = "+(a+b));
		break;
		case "sub":System.out.println("a-b = "+(a-b));
		break;
		case "mul":System.out.println("a*b = "+(a*b));
		break;
		case "div":System.out.println("a/b = "+(a/b));
		break;
		default:System.out.println("Invalid");
		}
	}

}
