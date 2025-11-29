package oopspkg;

class Student2{
	private int stID;
	private String name;
	public int getStID() {
		return stID;
	}
	public void setStID(int stID) {
		this.stID = stID;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	
}

public class Encapsulationpgm {

	public static void main(String[] args) {
		Student2 ob=new Student2();
		ob.setStID(001);
		ob.setName("HIIII");
		System.out.println(ob.getStID());
		System.out.println(ob.getName());

	}

}
