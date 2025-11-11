//Local Variable & Global Variable

package Testing_Practice;

public class Question5 {
	
	static int globalNum=10;
	static void sum(int num)
	{
		int localNum= 20;
		System.out.println(num+globalNum);
	}
	
	static void sub(int num)
	{
		System.out.println(num-localNum);
	}
	
}
