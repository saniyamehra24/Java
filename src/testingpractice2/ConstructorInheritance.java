package testingpractice2;

public class ConstructorInheritance {
	
	class Parent{
		Parent()
		{
			System.out.println("Hello Parent");
		}
	}


	class Child extends Parent{
		Child()
		{
			System.out.println("Hello Child");
		}
	}

	public static void main(String[] args)
	{
		ConstructorInheritance obj=new ConstructorInheritance();
	Child childObj=obj.new Child();
	}
}


