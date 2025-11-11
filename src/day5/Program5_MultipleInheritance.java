package day5;

interface Parent1
{
	int num=10;
	void print();
	
}

interface Parent2
{
	int num=20;
	void print();
	
}

class User implements Parent1,Parent2
{
	public void print()
	{
		System.out.println(num);
	}
}

public class Program5_MultipleInheritance {

}
