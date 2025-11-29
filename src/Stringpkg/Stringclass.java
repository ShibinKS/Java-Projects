package Stringpkg;

public class Stringclass {

	public static void main(String[] args) {
		String a="Hi Hello";
		String b="Hello";
		String c="hi";
		String d="hi hello";
		String e="       Hooiiii";
		
		System.out.println(a.equals(d));
		System.out.println(a.equalsIgnoreCase(d));
		System.out.println(c.concat(b));
		System.out.println(a.contains("Hi"));
		System.out.println(a.startsWith("Hi"));
		System.out.println(a.endsWith("Hello"));
		System.out.println(d.toUpperCase());
		System.out.println(a.toLowerCase());
		System.out.println(a.charAt(1));
		System.out.println(e.trim());
		System.out.println(b.length());
		System.out.println(d.replace("hi", "hooooooi"));
		
		String s1="Hiiiii iiii";
		char[] f=s1.toCharArray();
		for(char t:f) {
			System.out.println(t);
			
			String st="Hi Hello World";
			String[] arr=st.split(" ");
			for(String tmp:arr)
					{
				System.out.println(tmp);
					}
		}

	}

}
