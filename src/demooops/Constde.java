package demooops;



public class Constde {
		int num;
		String name;
	

	public void demoC(int num, String name) {
		this.num=num;
		this.name=name;
	}
	public void displayd() {
		System.out.println("Name = "+name);
		System.out.println("Num = "+num);
	}
	

	public static void main(String[] args) {
		Constde ob=new Constde(); 
		ob.name="shibin";
		ob.num=123;
		ob.displayd();
		

	}

}
