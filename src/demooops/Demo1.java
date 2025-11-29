package demooops;

class Animal{
	
	public void animalMethod() {
		System.out.println("Hiiiiiii");
	}
}

class Lion extends Animal{
	public void lionMethod() {
		System.out.println("I am Lion");
	}
}

public class Demo1 {

	public static void main(String[] args) {
		Lion ob=new Lion();
		ob.lionMethod();
		ob.animalMethod();

	}

}
