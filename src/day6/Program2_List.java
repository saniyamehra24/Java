//101 : Rajat
//102 : Rohan
//103 : Shreya

package day6;
import java.util.*;

class Student{
	private int rollno;
	private String name;
	
	public int getRollNo()
	{
		return rollno;
	}
	
	public void setRollNo()
	{
		this.rollno=rollno;
	}
	
	public String getName()
	{
		return name;
	}
	
	public void setName(String name)
	{
		this.name = name;
	}
	
	Student(int rollno, String name)
	{
		this.rollno=rollno;
		this.name = name;
	}
}

public class Program2_List {
	public static void main(String[] args) {
		ArrayList<Student>list=new ArrayList<Student>();
		Student obj1 = new Student(101,"Rajat");
		Student obj2 = new Student(102,"Rohan");
		Student obj3 = new Student(102,"Shreya");
		
		list.add(obj1);
		list.add(obj2);
		list.add(obj3);
		
		for(Student s:list)
		{
			System.out.println(s.getRollNo()+":"+s.getName());
		}

	}
}
