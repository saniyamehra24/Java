package testingpractice2;

class Parent
{
	Parent(String house)
	{
		this.house=house;
	}
	String house;
}

class Child extends Parent
{
	Child(String house)
	{
		this.house=house;
	}
	String car;
	
	void print()
	{
		super.house="";
	}
}

class GrandChild extends Child
{
	GrandChild(String house)
	{
		super(house);
	}
}
public class Super {

}
