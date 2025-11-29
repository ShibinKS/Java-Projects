//8) Average

package ScannerProgram;

import java.util.Scanner;

public class AverageofNum {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=10;
		int sum=0;
		System.out.println("Enter the numbers ");
		for(int i=0;i<n;i++)
		{
			int num=sc.nextInt();
			sum+=num;
		}
		int avg=sum/n;
		System.out.println("Average = "+avg);

	}

}
