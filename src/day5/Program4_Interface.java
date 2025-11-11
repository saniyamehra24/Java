package day5;

//interface cannot be instantiated
//all variables are public,static,final
//all methods are by default public and abstract
//also create static method

interface Itest
{
	int num1=10;
	public static int num2=10;
	void sum();
	public abstract void sub();
	
	static void hello()
	{
		System.out.println("hello");
	}
	
	default void bye()
	{
		System.out.println("bye");
	}
}

public class Program4_Interface {

}
