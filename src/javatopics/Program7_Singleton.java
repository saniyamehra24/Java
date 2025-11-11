package javatopics;

class Employee{
	static Employee obj;
	private Employee()
	{
		
	}
	static Employee getInstance()
	{
		if(obj==null)
			obj=new Employee();
		return obj;
	}
}

public class Program7_Singleton {
	public static void main(String[] args) {
		Employee obj1=Employee.getInstance();
		Employee obj2=Employee.getInstance();
		if(obj1==obj2)
			System.out.println("Same Object");

	}
}
