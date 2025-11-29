package oopspkg;

import java.util.Scanner;

interface Federalbank{
	public void acountdeatils();
	public void balance();
	public void deposit();
	public void withdraw();
}
class fedbank implements Federalbank{
	
	int balance=100000;
	static String bankname="fedbank";
	int withdraw;
	int accountNo;
	int deposit;
	Scanner sc=new Scanner(System.in);
	

	@Override
	public void acountdeatils() {
		System.out.println("enter your account number:");
		accountNo=sc.nextInt();
System.out.println("your account deatils:"+"\n"+accountNo+"\n"+bankname);

	}

	@Override
	public void balance() {
		System.out.println("your current balance is:"+balance);
		
	}

	@Override
	public void deposit() {
		System.out.println("enter deposit amount:");
		deposit= sc.nextInt();
		balance=balance+deposit;
		System.out.println("your final balance is:"+balance);
		
		
	}

	@Override
	public void withdraw() {
		System.out.println("enter amount for withdrawl:");
		withdraw=sc.nextInt();
		balance=balance-withdraw;
		System.out.println("your final balance is :"+balance);
		
	}
	
	
	
	
	
	
	
	
}

public class Bank {

	public static void main(String[] args) {
		fedbank ob=new fedbank();
		ob.acountdeatils();
		ob.balance();
		ob.withdraw();
		ob.deposit();
		
	

	}

}
