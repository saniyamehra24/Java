package day6;
import java.util.*;
import java.util.stream.*;


class Student1 implements Comparator<Student1>{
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
	
	Student1(int rollno, String name)
	{
		this.rollno=rollno;
		this.name = name;
	}
	
	public int compare(Student1 o1,Student1 o2)
	{
		return o2.getRollNo()-o1.getRollNo();
	}
}

public class Program4_List {
	public static void main(String[] args) {
		ArrayList<Student1>list=new ArrayList<Student1>();
		Student1 obj1 = new Student1(101,"Rajat");
		Student1 obj2 = new Student1(102,"Rohan");
		Student1 obj3 = new Student1(102,"Shreya");
		
		list.add(obj1);
		list.add(obj2);
		list.add(obj3);
		Collections.sort(list,new Student1Comparator());
		
		for(Student1 s:list)
		{
			System.out.println(s.getRollNo()+":"+s.getName());
		}

	}
}

