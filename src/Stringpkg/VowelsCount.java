package Stringpkg;

import java.util.Scanner;

public class VowelsCount {

		    public static void main(String[] args) {
		        Scanner sc = new Scanner(System.in);
		        System.out.print("Enter a string: ");
		        String str = sc.nextLine();
		        char[] c=str.toCharArray();
		        int count = 0;
		        
		        for(char temp:c) {
		        	if(temp=='a'||temp=='e'||temp=='i'||temp=='o'||temp=='u') 
		        	{
		        		count++;
		        	}
		        }
		        System.out.println("Vowel count= "+count);
		    }
	}
