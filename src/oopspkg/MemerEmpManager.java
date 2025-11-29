package oopspkg;

class Member{
	String name;
	int age;
	int phoneNo;
	String address;
	int salary;
	
	public void printDetails() {
		System.out.println("Name = "+name);
		System.out.println("Age = "+age);
		System.out.println("Phone No = "+phoneNo);
		System.out.println("Address = "+address);
		System.out.println("Salary = "+salary);
	}
}

class Employee extends Member{
	String memberSpecification;
	
	public void employeeMethod() {
		System.out.println("Member Specification = "+memberSpecification);
	}
}

class Manager extends Member{
	String department;
	
	public void managerMethod() {
		System.out.println("Department = "+department);
	}
}

public class MemerEmpManager {

	public static void main(String[] args) {
		Employee ob=new Employee();
		
		ob.name="Amith";
		ob.age=22;
		ob.phoneNo=98745635;
		ob.address="Kottayam";
		ob.salary=25000;
		ob.memberSpecification="QA Engineer";
		ob.printDetails();
		ob.employeeMethod();
		
		Manager ob2=new Manager();
		ob2.department="Development";
		ob2.name="Prajith";
		ob2.age=22;
		ob2.phoneNo=9898265;
		ob2.address="Thrissur";
		ob2.salary=25000;
		ob2.printDetails();
		ob2.managerMethod();
	}

}
