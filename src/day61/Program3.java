package day61;
import java.util.*;
import java.util.stream.*;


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

public class Program3 {
	public static void main(String[] args) {
		
		Student s1=new Student(5,"Bharat");
		Student s2=new Student(1,"Rima");
		Student s3=new Student(3,"Astha");

		List<Student>list=new ArrayList<Student>();
		list.add(s1);
		list.add(s2);
		list.add(s3);

		/*list.stream().filter(s->s.getName().length()>4)
		.forEach(s->System.out.println("rollno:"+s.getRollNo()));*/
		
		//////////////////////////////
		
		/*List<Integer>rollNoList=list.stream().map(Student::getRollNo)
				.collect(Collectors.toList());
		
		rollNoList.stream().forEach(System.out::println);*/
		
		//////////////////
		
		/*Optional<Integer>maxValue=list.stream().map(Student::getRollNo).reduce(Integer::max);
		System.out.println("max Rollno"+maxValue.get());
		
		Long count=list.stream().count();
		System.out.println("Count:"+count);*/
		
		///////////////
		
		Optional<Student>firstData=list.stream().sorted(Comparator.comparingInt(Student::getRollNo))
				.findFirst();
		System.out.println(firstData.get().getName()+":"+firstData.get().getRollNo());
		
		System.out.println("***limit***");
		list.stream().limit(2).forEach(s->System.out.println(s.getRollNo()+":"+s.getName()));
		
		System.out.println("***skip***");
		list.stream().skip(1).forEach(s->System.out.println(s.getRollNo()+":"+s.getName()));
		
		System.out.println("***sum***");
		int sum=list.stream().mapToInt(Student::getRollNo).sum();
		System.out.println(sum);
		
		System.out.println("***distinct***");
		list.stream().distinct().forEach(s->System.out.println(s.rollno +":"+s.name));
		
		Map<Integer,List<Student>>groupList=list.stream().collect(Collectors.groupingBy(Student::getRollNo));
		list.stream().collect(Collectors.groupingBy(Student::getRollNo));
		
		groupList.forEach((id,listData)->
		{
			System.out.println(id+":"+listData.stream().map(Student::getName).collect(Collectors.toList()));
		});
				
	}
}
