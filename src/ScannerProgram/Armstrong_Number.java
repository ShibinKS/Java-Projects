//10) Armstrong Number

package ScannerProgram;

import java.util.Scanner;

public class Armstrong_Number {

	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter value:");
        int num = sc.nextInt();
        int rem, sum = 0;
        int og = num;

        while (num > 0) {
            rem = num % 10;
            sum += rem * rem * rem;
            num = num / 10;
        }

        if (sum == og) {
            System.out.println(og+" is an Armstrong number");
        } else {
            System.out.println(og+" is not an Armstrong number");
        }
    }
}
