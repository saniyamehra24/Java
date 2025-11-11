package testcases;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

//import com.beust.jcommander.Parameters;

public class PaymentTest {
	
	@Parameters({"username","password"})
	@Test
	void methodParameter(String username,String password)
	{
		System.out.println("Method methodParameter:"+username+" "+password);

	}
	
	@Test(dataProvider="getData")
	void login(String username, String password)
	{
		System.out.println("Method Login"+username+" "+password);

	}
	
	@DataProvider
	
	Object[][] getData()
	{
	Object[][] data = new Object[3][2];
	data[0][0]="user1";
	data[0][1]="pass1";
	data[1][0]="user2";
	data[1][1]="pass2";
	data[2][0]="user3";
	data[2][1]="pass3";
	
	return data;
	}


	
	@BeforeSuite
	
	void beforeSuite()
	{
		System.out.println("Before Suite");
	}
	
	@AfterSuite

	
	void afterSuite()
	{
		System.out.println("After Suite");
	}
	
@BeforeTest
	
	void beforeTest()
	{
		System.out.println("Before Test");
	}
	
	@AfterTest

	
	void afterTest()
	{
		System.out.println("After Test");
	}
	
@BeforeClass
	
	void beforeClass()
	{
		System.out.println("Before Class");
	}
	
	@AfterClass

	
	void afterClass()
	{
		System.out.println("After Class");
	}
	
	
@BeforeMethod
	
	void beforeMethod()
	{
		System.out.println("Before Method");
	}
	
	@AfterMethod

	
	void afterMethod()
	{
		System.out.println("After Method");
	}
	
	void paid()
	{
		System.out.println("PAID TESTCASE");
	}
	
	void unpaid()
	{
		System.out.println("UNPAID TESTCASE");
	}
}
