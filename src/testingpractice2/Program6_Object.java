package testingpractice2;

public class Program6_Object {
	int empid;
	String empname;
	float salary;
	
	void print()
	{
		System.out.println("hello!"+empname);
	}
 
	public static void main(String[] args)
	{
		Employee emp = new Employee();
		emp.empid=101;
		emp.empname="Saniya";
		emp.salary=101;
		emp.print();
		System.out.println(":"+emp.salary+":"+emp.empid);
		
	}
}
