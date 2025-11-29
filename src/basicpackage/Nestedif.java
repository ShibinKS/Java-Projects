package basicpackage;

public class Nestedif {

	public static void main(String[] args) {
		int age=18;
		int weight=50;
		
		if(age>=18) {
			if(weight>=50) {
				System.out.println("Eligible for blood donation");
			}
			else {
				System.out.println("weight is below 50");
			}
		}
		else {
			System.out.println("Not eligible for blood donation");
		}

	}

}
