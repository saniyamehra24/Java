package day5;

class Employee{
	int empId;
	String empName;
	static String companyname;
	
	void hello()
	{
		System.out.println("hello"+companyname+this.empId+"");

	}
	
	static void bye()
	{
		System.out.println("bye"+companyname);

	}
	
	static {
		System.out.println("I am inside employee");
	}
	
	static class Address{
		static String state;
		static String country;
	}
}

public class Program1_Static {
	
	static {
		System.out.println("main method called");
	}
	
	static void sum()
	{
		
	}
	public static void main(String[] args) {
		Employee.companyname="coforge pvt limited";
		Employee.Address address = new Employee.Address();
		

		sum();
	}
}
