package testcases;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class SeleniumTest {
	
	ChromeDriver driver;

	@BeforeMethod
	void beforeMethod()
	{
		driver = new ChromeDriver();
	}
	
	@AfterMethod

	
	void afterMethod() throws InterruptedException
	{
		Thread.sleep(3000);
		driver.close();
	}
	
	@Test
	void methodA() throws InterruptedException
	{
		driver.get("httpsL://www.geeksforgeeks.org/");
		//Thread.sleep(3000);
		//driver.close();
	}
	
	@Test
	void methodB() throws InterruptedException
	{
		//ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.tutorialspoint.com/");
		//Thread.sleep(3000);
		//driver.close();
	}
	
	@Test
	void methodC() throws InterruptedException
	{
		//ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.tpointtech.com/");
		//Thread.sleep(3000);
		//driver.close();

	}
}
