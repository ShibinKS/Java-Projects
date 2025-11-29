//6) Sum of Odd and Even Numbers

package ScannerProgram;

import java.util.Scanner;

public class SumofOddandEven {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Size: ");
        int num = sc.nextInt();
        int[] listnum = new int[num];
        int even = 0;
        int odd = 0;

        System.out.println("Enter the numbers: ");
        for (int i = 0; i < num; i++) {  // FIXED: changed <= to <
            listnum[i] = sc.nextInt();
        }

        for (int i = 0; i < num; i++) {
            if (listnum[i] % 2 == 0) {
                even += listnum[i];
            } else {
                odd += listnum[i];
            }
        }

        System.out.println("Sum of Even Numbers = " + even);
        System.out.println("Sum of Odd Numbers = " + odd);
    }
}