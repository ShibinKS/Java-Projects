package basicpackage;

public class VariableTypes {
	
	int stID; //Instance variable
	static String companyName="Luminar"; //Static Variable

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		VariableTypes student1=new VariableTypes();
		System.out.println(student1.stID=100);
		student1.markDetails();
		
		VariableTypes student2=new VariableTypes();
		System.out.println(student2.stID=102);
		
		
		System.out.println(VariableTypes.companyName);
	}
	
	public void markDetails()
	{
		int mark=100; //local variable
		System.out.println("Mark="+mark);
	}

}
