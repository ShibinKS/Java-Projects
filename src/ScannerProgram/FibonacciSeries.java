//7) Fibonacci Series

package ScannerProgram;

import java.util.Scanner;

public class FibonacciSeries {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Values: ");
		int num=sc.nextInt();
		int a=0;
		int b=1;
		int f;
		System.out.print(a+""+b);
		for(int i=0;i<num;i++)
		{
			f=a+b;
			a=b;
			b=f;
			System.out.print(f);
		}

	}

}
