package testingpractice2;

class DataA
{
	protected void hello()
	{
		System.out.println("hello");
	}
}

class DataB extends DataA
{
	public void hello()
	{
		System.out.println("Bye");
	}
}

public class InheritanceAccess {

}
