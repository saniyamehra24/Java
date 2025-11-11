package selenium_Day11;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Program1_ClassName {
	public static void main(String[] args) throws InterruptedException{
		ChromeDriver driver = new ChromeDriver();
		Thread.sleep(3000);
		driver.get("https://testautomationpractice.blogspot.com/");
		Thread.sleep(3000);
		driver.manage().window().maximize();
		driver.findElement(By.className("form-control")).sendKeys("hello");
	}
}

