package testcases;

import org.testng.annotations.Test;

import com.beust.jcommander.Parameters;

public class PriorityTest {
	@Test(priority=1)
	void methodA()
	{
		System.out.println("Method A");
	}
	
	
	@Test(priority=2)
	void methodB()
	{
		System.out.println("Method B");

	}
	
	@Test(priority=0,groups="smoke")
	void methodC()
	{
		System.out.println("Method C");

	}
	
	@Test
	void loginData()
	{
		int num=10/0;
		System.out.println("loginData");
	}
	
	@Test(dependsOnMethods="loginData")
	void logoutData()
	{
		int num=10/0;
		System.out.println("logoutData");
	}
}
