package testcases;

import org.testng.annotations.Test;

public class MethodTest {
	@Test(enabled=false)
	void methodA()
	{
		System.out.println("Method A");
	}
	
	@Test(timeOut=2000)
	void methodB() throws InterruptedException
	{
		Thread.sleep(3000);
		System.out.println("Method B");
	}
}
