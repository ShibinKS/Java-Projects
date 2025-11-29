package oopspkg;

class Phone{
	public void phoneMethod() {
		System.out.println("Call");
	}
}

class Samsung extends Phone{
	public void samsungMethod() {
		System.out.println("Samsung Features");
	}
}

class Iphone extends Phone{
	public void iphoneMethod() {
		System.out.println("Iphone Features");
	}
}

public class HierarchicalInheritance {

	public static void main(String[] args) {
		Samsung ob=new Samsung();
		ob.phoneMethod();
		ob.samsungMethod();
		
		Iphone ob2=new Iphone();
		ob2.phoneMethod();
		ob2.iphoneMethod();

	}

}
