package ScannerProgram;

import java.util.Scanner;

public class MultidimentionalArray {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of rows and columns: ");
        int Arraysizerow = sc.nextInt();
        int Arraysizecol = sc.nextInt();

        int[][] num = new int[Arraysizerow][Arraysizecol];

        System.out.println("Enter the numbers:");
        for (int i = 0; i < Arraysizerow; i++) {
            for (int j = 0; j < Arraysizecol; j++) {
                num[i][j] = sc.nextInt();
            }
        }

        for (int i = 0; i < Arraysizerow; i++) {
            for (int j = 0; j < Arraysizecol; j++) {
                System.out.print(num[i][j] + " ");
            }
            System.out.println(); 
        }

		}
	}

