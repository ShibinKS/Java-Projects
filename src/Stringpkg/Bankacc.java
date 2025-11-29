package Stringpkg;

public class Bankacc {
	int accNo;
	String accHolderName;
	int balance;
	
	public Bankacc(int accNo, String accHolderName, int balance)
	{
		this.accNo=accNo;
		this.accHolderName=accHolderName;
		this.balance=balance;
	}
	
	public void display()
	{
		System.out.println(accNo);
		System.out.println(accHolderName);
		System.out.println(balance);
		System.out.println("");
	}

	public static void main(String[] args) {
		
		Bankacc ob=new Bankacc(987,"Manu",2500);
		ob.display();
		
		Bankacc ob2=new Bankacc(654,"Amith",10000);
		ob2.display();
		
		Bankacc ob3=new Bankacc(321,"Bless",1050);
		ob3.display();
		
		Bankacc ob4=new Bankacc(123,"Ashwajith",50000);
		ob4.display();
		

	}

}
