package testingpractice2;

class Student{
	
}

class test{
	
}
public class Object {
	static Object returnData(Object obj)
	{
		return obj;
	}
	public static void main(String[] args) {
		
		returnData("hello");
		returnData(12.3F);
		returnData(A);
		Student s1 = new Student();
		Object obj1 = s1;
		Object obj2 = "hello";
		Object obj3 = 123;
	}
}
