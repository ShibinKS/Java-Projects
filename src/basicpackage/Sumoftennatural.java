//4) Sum of 10 natural numbers

package basicpackage;

public class Sumoftennatural {

	public static void main(String[] args) {
		int num=0;
		for(int i=0;i<=10;i++) {
			num=i+num;
		}
		System.out.println("Sum of 10 natural numbers: "+num);

	}

}
