package testcases;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class CommentTest {
	
	@Test
	void feedback()
	{
		try {
		
		int num=10/0;
		System.out.println("FEEDBACK");
		}
		catch(Exception ex)
		{
			
		}
	}
	
	@Test
	void likeBtn()
	{
		System.out.println("Hello");
		SoftAssert soft= new SoftAssert();
		soft.assertTrue(false);
		System.out.println("Bye");
		soft.assertAll();
	}
}

//Hard assertion and soft assertion/verify