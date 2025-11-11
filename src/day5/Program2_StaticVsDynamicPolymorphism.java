package day5;

class Test{
	void print()   //using static keyword here it does not override
	{
		System.out.println("hello");
	}
}

class TestA extends Test{
	int subExam;
	void print()
	{
		System.out.println("bye");
	}
	
	void GetParentPrint()
	{
		super.print();
	}
}

public class Program2_StaticVsDynamicPolymorphism {
	public static void main(String[] args) {
		Test obj = new TestA();
		obj.print();
	}	
}
