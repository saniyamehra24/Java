package testingpractice2;

public class Constructor {
	
	int empid;
	String empname;
	float salary;
	
	void print()
	{
		System.out.println("hello!"+empname);
	}
	
	Constructor()
	{
		System.out.println("Constructor is called");
	}
	
	Constructor(int empid1)
	{
		empid=empid1;
	}
	
}
