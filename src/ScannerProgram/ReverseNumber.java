//5) Reverse of a number

package ScannerProgram;

import java.util.Scanner;

public class ReverseNumber {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter values: ");
		int a=sc.nextInt();
		int r=0;
		int digit;
		
		while(a>0)
		{
			digit=a%10;
			r=r*10+digit;
			a=a/10;
			
		}
		System.out.println(r);

	}

}
