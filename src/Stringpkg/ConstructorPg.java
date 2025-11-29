package Stringpkg;

public class ConstructorPg {
	int stId;
	String stName;
	
	public ConstructorPg(int stId, String stName) {
		this.stId=stId;
		this.stName=stName;
	}
	
	public void display()
	{
		System.out.println(stId);
		System.out.println(stName);
	}

	public static void main(String[] args) {
		
		ConstructorPg ob=new ConstructorPg(100,"Manu");
		ob.display();
		
		ConstructorPg ob2=new ConstructorPg(101,"Dany");
		ob2.display();
		
		ConstructorPg ob3=new ConstructorPg(102,"Jais");
		ob3.display();

	}

}
