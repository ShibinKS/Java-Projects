package oopspkg;

interface Bike{
	public void bikeSpeed();
	public void bikeAcceleration();
}

interface Motorbike extends Bike{
	
}

class Splendor implements Motorbike{

	@Override
	public void bikeSpeed() {
		System.out.println("Splendor speed");
		
	}

	@Override
	public void bikeAcceleration() {
		System.out.println("Splendor Acceleration");
		
	}
	
}

class Duke implements Bike{

	@Override
	public void bikeSpeed() {
		System.out.println("Duke speed");
		
	}

	@Override
	public void bikeAcceleration() {
		System.out.println("Duke Acceleration");
		
	}
	
}

public class Interafacepg {

	public static void main(String[] args) {
		Motorbike ob=new Splendor();
		ob.bikeSpeed();
		ob.bikeAcceleration();

	}

}
