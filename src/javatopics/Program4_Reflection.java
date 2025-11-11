package javatopics;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;

class Test{
	public int testId;
	protected final String testName="MATHS Exam";
	
}

public class Program4_Reflection {
	public static void main(String[] args) {
		Class<Test>obj=Test.class;
		Field[]fieldData=obj.getDeclaredFields();
		for(Field field:fieldData)
		{
			int modifier=field.getModifiers();
			System.out.println(field.getName()+" ");
			System.out.println(Modifier.toString(modifier));

		}
	}
}
