package oopspkg;

class Person{
	
		String name;
		int age;
		
}

class Student extends Person{
		int Student_id;
		public void display_student() {
			System.out.println("Student ID = "+Student_id);
			System.out.println("Name = "+name);
			System.out.println("Age = "+age);
	}
}

public class Per_Stu {

	public static void main(String[] args) {
		
		Student ob2=new Student();
		ob2.Student_id=001;
		ob2.name="Amith";
		ob2.age=23;
		ob2.display_student();

	}

}
