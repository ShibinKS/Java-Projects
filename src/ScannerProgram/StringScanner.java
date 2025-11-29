package ScannerProgram;

import java.util.Scanner;

public class StringScanner {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
//		System.out.println("Enter first name: ");
//		String a=sc.next();
//		System.out.println("Enter Last name: ");
//		String b=sc.next();
//		String c=a+b;
//		System.out.println(c);
		System.out.println("Enter a string: ");
		char c=sc.next().charAt(2);
		System.out.println(c);

	}

}
