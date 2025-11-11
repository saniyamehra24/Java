package day7;

import java.util.Set;

import org.openqa.selenium.Cookie;
import org.openqa.selenium.chrome.ChromeDriver;

public class Program9_Cookies {
	public static void main(String[] args) throws InterruptedException{
		ChromeDriver driver = new ChromeDriver();
		Thread.sleep(3000);
		driver.get("https://www.geeksforgeeks.org/");
		Thread.sleep(3000);
		driver.manage().window().maximize();
		Set<Cookie>cookieSet=driver.manage().getCookies();
		for(Cookie cookie:cookieSet)
		{
			System.out.println(cookie.getName()+" "+cookie.getValue());
		}
		driver.manage().deleteAllCookies();
		System.out.println("**********");
		cookieSet=driver.manage().getCookies();
		for(Cookie cookie:cookieSet)
		{
			System.out.println(cookie.getName()+" "+cookie.getValue());
		}
	}		
}
