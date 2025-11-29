package basicpackage;

public class Fruits {
	
	String fruitColour;
	int fruitPrice;

	public static void main(String[] args) {
		
		Fruits orange=new Fruits();
		orange.fruitColour="Orange";
		orange.fruitPrice=150;
		
		
		Fruits apple=new Fruits();
		System.out.println("APPLE");
		System.out.println(apple.fruitColour="Red");
		System.out.println(apple.fruitPrice=120);
		
		Fruits  mango=new Fruits();
		System.out.println("MANGO");
		System.out.println(mango.fruitColour="yellow");
		System.out.println(mango.fruitPrice=100);

	}

}
